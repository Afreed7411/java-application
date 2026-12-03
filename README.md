# JUnit + Jenkins Classroom Demo

A small Java 17 Maven application for teaching JUnit 5 unit tests and running them in a Jenkins Pipeline.

## Requirements

- JDK 17
- Apache Maven 3.8+
- Git
- Jenkins with Pipeline and JUnit plugins
- A Jenkins agent with Java 17 and Maven installed

## 1. Run locally first

From the project root:

```bash
java -version
mvn -version
mvn clean test
```

Expected result: `BUILD SUCCESS`, with 5 tests and 0 failures.

JUnit XML reports are generated in:

```text
target/surefire-reports/
```

## 2. Push the project to GitHub

Create an empty GitHub repository, then run:

```bash
git init
git add .
git commit -m "Add Java JUnit classroom demo"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
git push -u origin main
```

Replace the URL with your repository URL.

## 3. Prepare Jenkins

1. Open **Manage Jenkins > Plugins** and install/verify **Pipeline** and **JUnit** plugins.
2. Open **Manage Jenkins > Tools**.
3. Add a JDK installation named exactly `JDK17` (configure JAVA_HOME, or use the automatic installer if permitted).
4. Add a Maven installation named exactly `Maven3` (configure MAVEN_HOME, or use the automatic installer if permitted).
5. Ensure the Jenkins agent that will run this job has network access to download Maven dependencies.

The names `JDK17` and `Maven3` must match the names in the Jenkinsfile.

## 4. Create a Pipeline job

1. In Jenkins, select **New Item**.
2. Enter `junit-jenkins-demo`.
3. Select **Pipeline**, then click **OK**.
4. Under **Pipeline**, choose **Pipeline script from SCM**.
5. Select **Git** and enter your GitHub repository URL.
6. Set branch to `*/main`.
7. Set Script Path to `Jenkinsfile`.
8. Save and select **Build Now**.

For a public repository, credentials are not needed. For a private repository, configure Jenkins credentials and select them in the job.

## 5. Show the result

Open the build and inspect:

- **Console Output**: checkout, compilation and Maven test execution.
- **Test Result**: JUnit report published by the Jenkins JUnit plugin.
- **Workspace**: source code and generated `target/surefire-reports` files.

## 6. Demonstrate a failing test

Open `src/test/java/com/classroom/CalculatorTest.java` and temporarily change:

```java
assertEquals(30, calculator.add(10, 20));
```

to:

```java
assertEquals(99, calculator.add(10, 20));
```

Commit and push the change. Run the Jenkins job again.

Expected teaching point: Maven exits with a test failure, the pipeline fails, and Jenkins publishes the failed test report. Restore the expected value to `30`, commit, push and rebuild to get a green result.

## 7. Explain the flow to students

GitHub push -> Jenkins checkout -> Maven compile -> JUnit tests -> Jenkins publishes test report.

- **JUnit**: test framework that checks Java code.
- **Maven**: builds the Java project and invokes the tests.
- **Jenkins**: automates the pipeline and displays the test results.
- **JUnit XML report**: machine-readable test results that Jenkins can display.

## Troubleshooting

- `mvn: not found`: configure Maven in Jenkins Tools or install Maven on the agent.
- `JAVA_HOME is not defined`: configure JDK 17 for the agent and Jenkins tool installation.
- `No test report files were found`: confirm tests ran and `target/surefire-reports/*.xml` exists.
- `JDK17` or `Maven3` tool not found: tool names in Jenkins must exactly match the Jenkinsfile.
- `sh` not found on a Windows agent: use `bat 'mvn -B clean compile'` and `bat 'mvn -B test'` instead of the two `sh` steps.
