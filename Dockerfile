# Use official Kotlin/JDK image
FROM openjdk:17-jdk-slim

# Set working directory inside container
WORKDIR /app

# Copy Gradle wrapper and build files
COPY gradlew .
COPY gradle ./gradle
COPY build.gradle.kts .
COPY settings.gradle.kts .
COPY src ./src

# Make Gradle wrapper executable
RUN chmod +x gradlew

# Build the application
RUN ./gradlew installDist --no-daemon

# Expose port the app runs on
EXPOSE 8080

# Run the application
CMD ["./build/install/backend-server/bin/backend-server"]
