FROM openjdk:17-jdk-slim

Copy target/docker-demo.jar  /user/app/

WORKDIR /user/app

EXPOSE 8080

ENTRYPOINT ["java","-jar","docker-demo.jar"]