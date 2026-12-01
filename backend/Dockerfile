FROM eclipse-temurin:25-jdk AS build

WORKDIR /app

COPY .mvn .mvn
COPY mvnw pom.xml ./
RUN sh mvnw -B -q dependency:go-offline

COPY src ./src
RUN sh mvnw -B -q package -DskipTests

FROM eclipse-temurin:25-jre

WORKDIR /app

RUN useradd --system prisma
COPY --from=build /app/target/*.jar app.jar
USER prisma

ENV SPRING_PROFILES_ACTIVE=prod
# Sized for a 512 MB instance
ENV JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=60 -XX:+UseSerialGC -XX:MaxMetaspaceSize=160m"

EXPOSE 8080

CMD ["java", "-jar", "app.jar"]
