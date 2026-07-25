
FROM maven:3.9.9-eclipse-temurin-21 AS builder

WORKDIR /app

ENV MAVEN_OPTS="-Dhttps.protocols=TLSv1.2"

COPY pom.xml .
COPY src ./src

# Removed go-offline — just build directly
RUN mvn clean package -DskipTests -B

FROM eclipse-temurin:21-jre AS runner

WORKDIR /app

COPY --from=builder /app/target/api-gateway-0.0.1-SNAPSHOT.jar ./app.jar

EXPOSE 4004

ENTRYPOINT ["java", "-jar", "app.jar"]