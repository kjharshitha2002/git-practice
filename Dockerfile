FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY target/*.jar raj.jar
ENTRYPOINT ["java","-jar","raj.jar"]