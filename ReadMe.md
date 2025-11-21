### Prerequisites
- Language - Java 17
- Automation Tool - RestAssured
- Test Framework - Junit 4.12
- Build Tool - Maven
- IDE - Intellij Idea Tool

#### Tested on OS
 Mac

#### To execute all tests, run below command in terminal
mvn test

#### To execute a particular test, run below command in terminal. E.g below command executes tags=@405DeleteError
mvn test -Dcucumber.filter.tags=@405DeleteError

#### To check the HTML report, please check the target folder
Open cucumber-report.html