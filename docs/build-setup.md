# Build Setup Decision

- **Tooling:** Gradle Wrapper (`./gradlew`) + `gradle/actions/setup-gradle@v6` in GitHub Actions.
- **Why:** Pins a single Gradle version for repeatable builds, caches dependencies, and checks wrapper integrity without manually managing Android build APIs.
