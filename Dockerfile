# ===== Etapa 1: Construcción del proyecto =====
FROM maven:3.8.3-openjdk-17 AS build
WORKDIR /app

# Copiamos el POM y el código fuente
COPY pom.xml .
COPY src ./src

# Construimos el JAR sin ejecutar tests
RUN mvn clean package -DskipTests


# ===== Etapa 2: Imagen final para producción =====
FROM eclipse-temurin:17-jdk
WORKDIR /app

# Copiamos el JAR generado desde la etapa de build
COPY --from=build /app/target/gestioneventosescom-0.0.1-SNAPSHOT.jar app.jar

# Render usa PORT, pero Spring Boot usa 8080 por defecto
ENV PORT=8080
EXPOSE 8080

# Ejecutamos la app
ENTRYPOINT ["java", "-jar", "app.jar"]
