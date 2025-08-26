FROM ubuntu:latest As build

RUN apt-get update
RUN apt-get install -y openjdk-17-jdk

COPY . .

RUN apt-get install -y maven
RUN mvn clean install

EXPOSE 8080

COPY --from=build /target/TodoList-0.0.1-SNAPSHOT.jar TodoList.jar

ENTRYPOINT [ "java", "-jar", "app.jar" ]