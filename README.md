# gUFO-XML 1.1

A gUFO specification ontology. Namespace `https://hiltonroscoe.com/ns/gufo/xml11#`. Turtle prefix `xml11`.

The gate is `com.hiltonroscoe.gufo:gufo-harness`. This repository does not vendor gUFO or the gUFO shapes. `Bundled.gufoOntology()` and `Bundled.gufoShapes()` supply them. Manifest and registry terms are `https://hiltonroscoe.com/ns/gufo/coverage#`, prefix `cov`, from `com.hiltonroscoe.gufo:gufo-coverage`. Clause and coverage individuals stay in this namespace. The spine declares `cov:clauseNumber` and does not import the vocabulary. Glossary generation, content-model automata, and infoset lowering are not part of the harness. Add them here only when this specification needs them.

## Edition

XML 1.1 (Second Edition), 16 August 2006. The pinned copy is `references/REC-xml11-20060816.html`. The First Edition of 4 February 2004 is cited and not modeled.

Normative reference A.1 names XML 1.0 (Fourth Edition). That copy is `references/REC-xml-20060816.html`. The family ontology `https://hiltonroscoe.com/ns/gufo/xml#` models XML 1.0 Fifth Edition, 26 November 2008. This ontology cites that edition, aligns with `markup:alignsWith`, and does not import it. `xml11:Document` is not a subclass of the XML 1.0 document class: the cited Fourth Edition name list differs, and NEL and the control-character rules differ from Fifth Edition Char.

Also pinned: `references/rfc2119.txt`, `references/rfc3066.txt`, and `references/rfc3986.txt`. Unicode 4.0 and ISO/IEC 10646 are cited and not pinned. The clause map records why.

The gate re-extracts each `.html`, `.htm`, `.xhtml`, `.xml`, and `.txt` file in `references/` and compares it with `ontology/extracted-manifest.txt` and `ontology/provisions.tsv`.

## Gate

```powershell
.\ci\gate.ps1
```

The gate is the OWL 2 DL profile, HermiT consistency and coherence, gUFO SHACL, the competency catalog, and a coverage entry for every leaf. `cq/foundational-cq.ttl` and `cq/documents-cq.ttl` are the question lists. A negative is an inconsistency probe or an asserted `owl:disjointWith`. A phase passes only when all of them pass. The sibling checkouts `../gufo-markup` and `../gufo-citation` supply those imports. `gufo-xml1.0` is not a sibling this build requires.

Definitions in the Turtle are original wording. `xml11:specQuote` is declared and unused.

When the gate fails, use `skills/ontology-inconsistency-triage/`. Fix a modeling error. Stop when the specification text does not force the reading.

## Layout

```
references/                    pinned edition and the incorporated texts that have a local copy
ontology/foundational.ttl      spine. Imports gUFO and markup. No domain class
ontology/foundational-abox.ttl spine examples. Empty
ontology/documents.ttl         document, element, character, name, and line-break classes
ontology/documents-abox.ttl    one recommendation, one document, the two character-rule individuals
ontology/alignment-xml1.ttl    markup:alignsWith only. No XML 1.0 import
ontology/references.ttl        citation records. Imports the citation vocabulary
ontology/clauses.ttl           leaf manifest
ontology/coverage.ttl          one Coverage- entry per leaf
ontology/extracted-manifest.txt  re-extraction of references/
ontology/provisions.tsv        requirement rows from that extraction
cq/                            competency-question catalogs the gate executes
docs/clause-map.md             clause to phase map
eventb/                        Camille text and the Event-B coverage registry
tests are under src/test/java
skills/ontology-inconsistency-triage/
skills/eventb-spec-reading/
ci/gate.ps1
```

## Event-B

Clause 2.11 is the transition. `eventb/line-break/` normalizes the document entity. `eventb/line-break-form/` translates each source form to a line feed, and it does not translate a form that contains NEL or the line separator from inside a declaration. The closure is `https://hiltonroscoe.com/ns/gufo/xml11#documents`, which imports gUFO and markup. A parsed entity other than the document, a processor, and a parse are not classes of that closure. `https://hiltonroscoe.com/ns/gufo/xml#` is not imported, and gufo-markup has no Event-B model. The registry does not import the documents module. Rodin saves are not committed.

The spine declares no domain class. Modules of this specification import gUFO and markup, and the alignment and example modules import the documents module. They do not import the spine IRI, because the gate unions these files into that ontology. Do not add classes to another specification's namespace.

Each later phase is one module, one A-box, one catalog, and one gate test. A normative production is encoded, or recorded with a rationale that names an expressivity limit. Productions after the document, character, name, and end-of-line claims are not leaves yet.
