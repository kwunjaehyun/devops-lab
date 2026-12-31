# 1단계: 빌드용 이미지. Maven과 JDK가 들어 있어 내 PC에는 Java가 없어도 된다
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /src
# pom.xml을 먼저 복사하면, 코드만 고쳤을 때 라이브러리를 다시 받지 않는다
COPY pom.xml .
RUN mvn -q dependency:go-offline
COPY src ./src
RUN mvn -q package

# 2단계: 실행용 이미지. 결과물 jar만 가져오므로 가볍다
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /src/target/app.jar app.jar
# 관리자(root)가 아닌 일반 사용자로 실행한다
USER 1000
# 문서용 표시다. 실제로 포트를 여는 것은 compose의 ports다
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
