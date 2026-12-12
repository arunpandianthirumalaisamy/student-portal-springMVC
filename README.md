# Student Course Registration Portal (plain Spring MVC, no Spring Boot)

Spring Framework 6.1, Thymeleaf 3.1, Hibernate Validator 8, Java 17, packaged as a WAR
for Tomcat 10.1+ (Jakarta EE 10). Data is kept in memory and resets on restart.

## Run (easiest: Maven downloads Tomcat for you)
    mvn clean package cargo:run
Open http://localhost:8080/student-portal/   (stop with Ctrl+C)

## Run on your own Tomcat
    mvn clean package
Copy target/student-portal.war into Tomcat 10.1's webapps folder and start Tomcat.
Do NOT use Tomcat 9 or older: it uses javax.* and will not work with Spring 6.

## IDE
IntelliJ Ultimate / Eclipse: add a Tomcat 10.1 run configuration and deploy the
"student-portal:war exploded" artifact with context path /student-portal.

## Key differences from the Spring Boot version
- No @SpringBootApplication: WebAppInitializer registers DispatcherServlet (replaces web.xml)
- WebConfig declares template resolver, template engine and view resolver by hand
- Templates live in src/main/webapp/WEB-INF/templates
- Packaged as WAR and run on an external Tomcat
- Every dependency version is managed by you in pom.xml
