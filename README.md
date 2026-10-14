# protomap-test-java

A synthetic Java code base for testing [ProtoMap](https://protomap.ai) by [HoundDog.ai](https://hounddog.ai). It is part
of the code of Acme, a fictional company.

The code mixes in, on purpose, what makes static analysis of real code bases hard, and `expected.json` is the answer key
of what a scanner should find in it.

Acme's code is spread over multiple repositories, one per programming language. They were generated together from one
catalog of Acme's APIs. Each owns its own domains and calls the others' services, so it holds copies of the protobuf
files it needs from them, byte for byte as their owners have them. Scan them together to follow calls and data from one
repository to another.

| Repository                                                                         | Language   |
|------------------------------------------------------------------------------------|------------|
| [protomap-test-csharp](https://github.com/hounddogai/protomap-test-csharp)         | C#         |
| [protomap-test-golang](https://github.com/hounddogai/protomap-test-golang)         | Go         |
| **protomap-test-java** (this one)                                                  | Java       |
| [protomap-test-javascript](https://github.com/hounddogai/protomap-test-javascript) | JavaScript |
| [protomap-test-kotlin](https://github.com/hounddogai/protomap-test-kotlin)         | Kotlin     |
| [protomap-test-python](https://github.com/hounddogai/protomap-test-python)         | Python     |
| [protomap-test-rust](https://github.com/hounddogai/protomap-test-rust)             | Rust       |
| [protomap-test-swift](https://github.com/hounddogai/protomap-test-swift)           | Swift      |
| [protomap-test-typescript](https://github.com/hounddogai/protomap-test-typescript) | TypeScript |

## Repository Layout

A modular finance server on Java 21 and Spring Boot 3, built with Maven:

- `api/`: compiles the protobuf files in `proto/` with protobuf-maven-plugin. The generated messages and grpc-java stubs
  stay under each module's `target/` and are not committed.
- `domains/`: constructor-injected workflows, gRPC endpoints, mapper interfaces and implementations, record DTOs, and
  JDBC repository adapters.
- `platform/`: channel lookup, deadlines, codecs, retries, and event executors.
- `application/`: discovers every `@GrpcService` endpoint behind a global interceptor that checks identity. Its jobs and
  admin commands run under separate Spring profiles.

PostgreSQL is the normal store; the `smoke` profile uses H2.

## Build and Run

Build from the repository root with Maven 3.9 and Java 21 or newer. The build forks compilation by API module to bound
memory. Leave out `-DskipTests` to also run the platform tests and the transport checks of each service's busiest and
streaming methods.

```sh
mvn -q -B package -DskipTests
java -jar application/target/application-1.0.0-SNAPSHOT.jar --spring.profiles.active=smoke
```

The second command starts the server locally with the `smoke` profile. Set `ACME_SERVICE_TOKEN` to the credential of its
identity lookups.

## Added Code and Benchmark Labels

`tools/grow` (seed 20261116) added ordinary application code to this repository, and 16 programs whose jobs carry rpc
responses to other rpcs through constructs a static analysis cannot resolve. All of it is under
`application/src/main/java/com/acme/finance/kit/`, `application/src/test/java/com/acme/finance/kit/`,
`application/src/main/java/com/acme/finance/closeops/`, `application/src/test/java/com/acme/finance/closeops/`,
`application/src/main/java/com/acme/finance/cashmgmt/`, `application/src/test/java/com/acme/finance/cashmgmt/`,
`application/src/main/java/com/acme/finance/spendctl/`, `application/src/test/java/com/acme/finance/spendctl/`,
`application/src/main/java/com/acme/finance/credit/`, `application/src/test/java/com/acme/finance/credit/`,
`application/src/main/java/com/acme/finance/taxops/`, `application/src/test/java/com/acme/finance/taxops/`,
`application/src/main/java/com/acme/finance/fpna/`, `application/src/test/java/com/acme/finance/fpna/`,
`application/src/main/java/com/acme/finance/revrec/`, `application/src/test/java/com/acme/finance/revrec/`,
`application/src/main/java/com/acme/finance/leasing/`, `application/src/test/java/com/acme/finance/leasing/`,
`application/src/main/java/com/acme/finance/investor/`, `application/src/test/java/com/acme/finance/investor/`,
`application/src/main/java/com/acme/finance/regreport/`, `application/src/test/java/com/acme/finance/regreport/`,
`application/src/main/java/com/acme/finance/ops/`.

- The ordinary code (domain models, validation rules, stores and caches, adjustment engines, reports, workflows, feature
  flags, retries, command-line tools, and unit tests) makes no gRPC calls, so it adds no flows.
- Each planted job reads one rpc's response and hands some of its fields to one or more implementations, each calling
  another rpc. Which implementations run is decidable from the code of the functions on the flow's path. A flow through
  one that runs is in `flows`, with a `pattern` ending in `_real`, or the plain pattern name when every implementation
  runs; one through an implementation that cannot run is in `forbidden_flows`, with the full source and target and a
  pattern ending in `_decoy`.
- `benchmark` in `expected.json` names the generator, its seed, the new patterns, the new code's path and function
  prefixes, and the planted programs' islands. The labels are complete for the new code: every real flow it creates is
  in `flows`, so a flow the scanner reports in the new code that is not there is false.
- New `flows` entries are `known_gap` unless the scanner already finds them. Unlike the other `forbidden_flows`, which
  only name a source, the `_decoy` entries name an endpoint pair; `fixture_coverage.rs`, which reads only their source
  and target kind, lists the ones the scanner reports.

| Pattern | What decides which implementation runs | True | False |
|---|---|---:|---:|
| `direct_call` | nothing: one concrete call, which the scanner finds certain | 94 | 0 |
| `dispatch_closure_map` | a map of closures, one called by a constant key | 85 | 140 |
| `dispatch_filter_loop` | a loop over keyed implementations that skips all but one key | 54 | 87 |
| `dispatch_index` | a list of implementations, one taken by a constant index | 77 | 139 |
| `dispatch_registry` | a registry of implementations looked up by a constant key | 151 | 277 |
| `dispatch_runtime` | run-time data, so each implementation may run | 88 | 0 |
| `dispatch_subclass` | the one subclass the code constructs, whose hook a base class's template method calls | 76 | 159 |
| `dispatch_switch` | a selector's switch on a kind its caller passes as a constant | 114 | 201 |
| `fanout_all` | nothing: a loop runs every implementation | 83 | 0 |
