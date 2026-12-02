package com.hiltonroscoe.gufo.xml11;

import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Property;
import org.apache.jena.rdf.model.RDFNode;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The Event-B registry stays beside the ontology. The reasoned files do not
 * name its vocabulary, and each formalized guard and action is the Camille text.
 */
class EventBCoverageTest {

    private static final String VOCABULARY = "https://hiltonroscoe.com/ns/gufo/eventb-coverage#";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final Set<String> SAVE_EXTENSIONS = Set.of(
            ".buc", ".bum", ".bpr", ".bps", ".bpo", ".bcm", ".bcc");

    @Test
    void reasonedOntologyDoesNotNameTheEventBVocabulary() throws Exception {
        for (String relative : List.of(
                "ontology/foundational.ttl",
                "ontology/foundational-abox.ttl",
                "ontology/documents.ttl",
                "ontology/documents-abox.ttl",
                "ontology/alignment-xml1.ttl",
                "ontology/references.ttl")) {
            String text = Files.readString(ROOT.resolve(relative), StandardCharsets.UTF_8);
            assertFalse(text.contains(VOCABULARY), relative);
        }
    }

    @Test
    void registryStaysBesideTheDocumentsModule() throws Exception {
        Path eventb = ROOT.resolve("eventb");
        assertTrue(Files.isDirectory(eventb));
        try (var walk = Files.walk(eventb)) {
            var files = walk.filter(Files::isRegularFile).toList();
            assertFalse(files.isEmpty());
            for (Path file : files) {
                String name = file.getFileName().toString().toLowerCase(Locale.ROOT);
                int dot = name.lastIndexOf('.');
                String extension = dot < 0 ? "" : name.substring(dot);
                assertFalse(SAVE_EXTENSIONS.contains(extension), file.toString());
                if (!name.endsWith(".ttl")) {
                    continue;
                }
                String text = Files.readString(file, StandardCharsets.UTF_8);
                assertTrue(text.contains("owl:imports <" + VOCABULARY + ">"), file.toString());
                assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xml11#documents>"),
                        file.toString());
                assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xml11#>"),
                        file.toString());
                assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xml#>"),
                        file.toString());
            }
        }
    }

    @Test
    void formalizedPredicatesMatchTheCamilleText() throws Exception {
        Path eventb = ROOT.resolve("eventb");
        try (var walk = Files.walk(eventb)) {
            var registries = walk.filter(path -> path.getFileName().toString().endsWith(".ttl")).toList();
            assertFalse(registries.isEmpty());
            for (Path registry : registries) {
                Model model = ModelFactory.createDefaultModel();
                model.read(registry.toUri().toString(), "TTL");
                Property component = model.createProperty(VOCABULARY + "rodinComponent");
                Property guard = model.createProperty(VOCABULARY + "guard");
                Property action = model.createProperty(VOCABULARY + "action");
                var rows = model.listSubjectsWithProperty(component).toList();
                for (var row : rows) {
                    String fileName = row.getRequiredProperty(component).getString();
                    int dot = fileName.lastIndexOf('.');
                    String stem = fileName.substring(0, dot);
                    String text = Files.readString(camille(eventb, stem), StandardCharsets.UTF_8);
                    for (RDFNode formula : model.listObjectsOfProperty(row, guard).toList()) {
                        assertTrue(text.contains(formula.asLiteral().getString()),
                                formula + " missing from " + stem);
                    }
                    for (RDFNode formula : model.listObjectsOfProperty(row, action).toList()) {
                        assertTrue(text.contains(formula.asLiteral().getString()),
                                formula + " missing from " + stem);
                    }
                }
            }
        }
    }

    private static Path camille(Path eventb, String stem) throws Exception {
        try (var walk = Files.walk(eventb)) {
            return walk.filter(path -> path.getFileName().toString().equals(stem + ".camille"))
                    .findFirst()
                    .orElseThrow(() -> new AssertionError("no Camille file " + stem));
        }
    }
}
