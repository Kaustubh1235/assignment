# This first line specifies the base image we will build from.
# It's an official image that includes Java 17 (JDK).
FROM eclipse-temurin:17-jdk-jammy

# Set the working directory inside the container to /app
WORKDIR /app

# This command copies the compiled Java application (the .jar file)
# from your computer's 'target' directory into the container at /app/app.jar
COPY target/*.jar app.jar

# This tells Docker that the container listens on port 8081 at runtime.
EXPOSE 8081

# This is the command that will be run when the container starts.
# It's the same as running "java -jar app.jar" in the terminal.
ENTRYPOINT ["java", "-jar", "app.jar"]