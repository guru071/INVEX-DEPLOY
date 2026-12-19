FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app
COPY INVEX-JAVA/ ./
RUN chmod +x mvnw && ./mvnw -B -DskipTests package

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENV JAVA_TOOL_OPTIONS="-XX:+UseG1GC -XX:MaxRAMPercentage=65.0"
ENTRYPOINT ["java", "-jar", "app.jar", "--spring.profiles.active=prod"]
