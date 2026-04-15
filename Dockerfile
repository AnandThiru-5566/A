FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/product-api.jar product-api.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "product-api.jar"]