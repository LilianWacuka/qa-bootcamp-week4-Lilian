# QA Bootcamp, Week 4: Java starter

A small Maven project for Monday and Tuesday of Week 4. You read it, change it and run it. You don't write a Java project from scratch.

## What is in it

| Path | What it is |
| --- | --- |
| `src/main/java/.../validator` | The profile validator you wrote in TypeScript (Week 2) and Python (Week 3), now in Java |
| `src/test/java/.../validator` | Four JUnit tests for it (Monday) |
| `src/test/java/.../api` | Three REST Assured tests for the Toolshop API (Tuesday) |
| `pom.xml` | The Maven file: dependencies and versions |

## Run the tests

Use the Maven wrapper, so you don't have to install Maven. On a Mac or Linux:

```bash
./mvnw test -Dtest=ProfileValidatorTest
```

On Windows:

```bash
mvnw.cmd test -Dtest=ProfileValidatorTest
```

Expected: `Tests run: 4, Failures: 0, Errors: 0`. The first run downloads Maven and the libraries, so it takes a few minutes and needs internet.

To run the Toolshop API tests on Tuesday, use `-Dtest=ToolshopApiTest`. Without `-Dtest`, every test runs.

## Java version

JDK 17 or newer. JDK 21 is recommended. Check with `java -version`.

## Can't install Java?

Open this repo on GitHub, choose Code, then Codespaces, then Create codespace. The `.devcontainer` folder sets up Java and Maven for you. Codespaces has a monthly free allowance, so use it only if a local install fails.

# Notification label

`ProfileValidator.notificationLabel(User user)` returns a readable label for a
user's notification preference:

| Profile value | Label |
| --- | --- |
| Notifications are `true` | `"on"` |
| Notifications are `false` | `"off"` |
| The user, settings, or notifications value is missing (`null`) | `"not set"` |

This is different from `ProfileValidator.isNotified(User user)`, which returns a
boolean and treats missing settings or a missing notifications value as `false`.

## Tests

`ProfileValidatorTest` checks the `"on"`, `"off"`, and `"not set"` outcomes,
including profiles with no settings and settings with no notifications value.
It also tests `isNotified` for enabled notifications and missing profile values.
The implementation handles a `null` user too, although this test class does not
currently include a dedicated case for it.

## Run the tests

Run the profile validator tests from the project root.

On macOS or Linux:

```bash
./mvnw test -Dtest=ProfileValidatorTest
```

On Windows:

```bat
mvnw.cmd test -Dtest=ProfileValidatorTest
```

To run every test in the project instead, run `./mvnw test` on macOS or Linux,
or `mvnw.cmd test` on Windows. The Maven wrapper may download Maven and
dependencies the first time it runs.

