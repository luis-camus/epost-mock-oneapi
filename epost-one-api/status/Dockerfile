# syntax=docker/dockerfile:1

# ---- Build stage (with Maven & JDK) ----
FROM --platform=$BUILDPLATFORM maven:3.9.9-eclipse-temurin-17 AS builder
WORKDIR /app

# Leverage cache: copy pom first, warm deps
COPY pom.xml .
RUN mvn -q -B -DskipTests dependency:go-offline

# Copy sources and build
COPY src ./src
RUN mvn -q -B clean package -DskipTests

# ---- Runtime stage (JRE only) ----
FROM --platform=$TARGETPLATFORM eclipse-temurin:17-jre
WORKDIR /app

# IMPORTANT: copy from the *builder* stage (not "build")
COPY --from=builder /app/target/*.jar /app/app.jar

EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]