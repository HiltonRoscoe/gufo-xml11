# Clause-to-phase map

XML 1.1 (Second Edition), 16 August 2006. W3C Recommendation. Tracks `https://www.w3.org/TR/2006/REC-xml11-20060816/`.

The First Edition, 4 February 2004, is an earlier family member. It is cited and not modeled. No corrigendum is in force beyond the Second Edition text.

## Pinned copies

| Document | File | Why it is here |
|---|---|---|
| XML 1.1 (Second Edition) | `references/REC-xml11-20060816.html` | The tracked edition |
| XML 1.0 (Fourth Edition) | `references/REC-xml-20060816.html` | The edition normative reference A.1 names |
| IETF RFC 2119 | `references/rfc2119.txt` | Requirement words |
| IETF RFC 3066 | `references/rfc3066.txt` | Language tags as cited. Not BCP 47 |
| IETF RFC 3986 | `references/rfc3986.txt` | URI syntax as cited |

Not pinned. The Unicode Standard, Version 4.0, is a book and the reference says it is updated from time to time. ISO/IEC 10646-1:2000 and ISO/IEC 10646-2:2001 have no local text (`BLOCKED_SOURCE`). The IANA character-set registry is not a dated edition. No code point is an OWL individual.

## Reference decisions

Decide one row before the first axiom of a construct. The choice is also in the module comment.

| Construct | Relation | Where it is written |
|---|---|---|
| gUFO | Import | Every core module |
| markup | Import | The spine. Publication, formal language, constraint, violation, amends, and alignsWith |
| XML 1.0 | Citation, then alignment | `ontology/references.ttl` and `ontology/alignment-xml1.ttl`. A.1 cites XML 1.0 (Fourth Edition). `https://hiltonroscoe.com/ns/gufo/xml#` models XML 1.0 Fifth Edition, 26 November 2008. The cited edition is not the modeled edition, so this ontology does not import it. `markup:alignsWith` is not a subclass |
| XML 1.1 First Edition | Citation | `ontology/references.ttl`. Not tracks. No `modeledBy` back to this ontology |
| Unicode 4.0 | Citation | `ontology/references.ttl`. No import |
| ISO/IEC 10646 | Citation | `ontology/references.ttl`. No import. No code-point enumeration |
| RFC 2119, RFC 3066, RFC 3986, IANA charsets | Citation | `ontology/references.ttl`. No import. No second class for a language tag or a URI |

The false axiom, stated in `ontology/documents.ttl` and `ontology/alignment-xml1.ttl`: Fifth Edition Char excludes NEL (U+0085) and the C0 controls, and it admits U+007F through U+0084 and U+0086 through U+009F as literal characters. This edition includes NEL, treats NEL as a line ending, and admits those controls only as character references. The cited Fourth Edition name list is a closed list. NameStartChar and NameChar of this Second Edition match the Fifth Edition productions. That match is not a subclass, and this ontology does not assert that the Fifth Edition name productions differ.

`https://hiltonroscoe.com/ns/gufo/xml11#Document` is not a subclass of `https://hiltonroscoe.com/ns/gufo/xml#Document`.

## gUFO

How a class uses gUFO is recorded in `gufo-harness/docs/gufo-use-rules.md`. The spine declares no domain class. Each class below names the particular, then the stereotype.

| Class | Particular | Stereotype |
|---|---|---|
| Xml11Recommendation | object | SubKind of markup:Recommendation |
| Xml11Language | abstract individual | AbstractIndividualType |
| Document | object | Kind, under functional complex |
| Element | object | Kind, under functional complex |
| RootElement | object | SubKind |
| ElementType | types | Type. The type is not the element |
| Character, RestrictedChar, NelCharacter | abstract individual | AbstractIndividualType |
| CharacterRules and its two edition classes | abstract individual | AbstractIndividualType. The edition classes are disjoint |
| NameRules, NameCharacter | abstract individual | AbstractIndividualType |
| LineBreakNormalization | event | EventType |

No quality. No relator. No processor class. A direct Kind of Object is not used.

## Phases

| Phase | Module | Leaves |
|---|---|---|
| P1 | `ontology/foundational.ttl` | None. The spine imports gUFO and markup only |
| P2 | `ontology/documents.ttl` | 2.1, 2.2, 2.3, 2.11 |

Later productions are not leaves. They are not closed by a recorded rationale.

| Leaf | Title | Status | Addressed by |
|---|---|---|---|
| 2.1 | Well-Formed XML Documents | encoded | Document |
| 2.2 | Characters | encoded | Character |
| 2.3 | Common Syntactic Constructs | encoded | NameCharacter |
| 2.11 | End-of-Line Handling | encoded | LineBreakNormalization |

Section 2 is the parent and is not a leaf. Whitespace, literals, and the rest of clause 2.3 are not leaves of this claim. Clause 4.3.3, which 2.2 points at for encoding detection, is not a leaf of this claim.

The leaf enumeration is `ontology/clauses.ttl`. Coverage is `ontology/coverage.ttl`. One entry per leaf. Predicates are the `cov` vocabulary at `https://hiltonroscoe.com/ns/gufo/coverage#`. Individuals stay in this namespace.

Competency questions are `cq/foundational-cq.ttl` and `cq/documents-cq.ttl`. A negative is `inconsistency` or `disjoint`. The forbidden subclass is an inconsistency probe. An expected count of 0 is not used.
