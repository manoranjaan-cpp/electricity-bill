FROM eclipse-temurin:8-jdk

WORKDIR /app

COPY target/electricity-app-1.0-SNAPSHOT.jar app.jar

CMD ["java", "-jar", "app.jar"]