# RSA 데모

## Docker 이미지로 테스트하기

#### `Dockerfile`

```dockerfile
FROM eclipse-temurin:8-jdk

ENV JAVA_HOME=/opt/java/openjdk
ENV PATH="${JAVA_HOME}/bin:${PATH}"

WORKDIR /workspace

COPY . /workspace

RUN chmod +x ./mvnw

CMD ["/bin/bash"]
```

#### `.dockerignore`

```
.git
target
```

#### `Try.java`

```java
//String key = "%s^%s^%s".formatted(cid, sid, ts);
String key = new StringBuffer().append(cid).append("^").append(sid).append("^").append(ts).toString();
```

#### `pom.xml`

```pom.xml
    ...
    <properties>
        <maven.compiler.source>1.8</maven.compiler.source>
        <maven.compiler.target>1.8</maven.compiler.target>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
		...
```

#### `maven-wrapper.properties`

이미지에서 메이븐을 실행했을 때

```sh
root@3632542ab75b:/workspace# ./mvnw compile
Error: Failed to validate Maven distribution SHA-256, your Maven distribution might be compromised.
If you updated your Maven version, you need to update the specified distributionSha256Sum property.
```

이런 에러가 발생한다면 `distributionSha256Sum` 라인을 지운다.

```
#distributionSha256Sum=5af3b743dd8b876b5c45da33b676251e5f1687712644abb4ee519ca56e1d89ce
```

#### 컨테이너 이미지 빌드

```sh
docker buildx build -t java-8-rsa-demo .

docker images
```

#### 컨테이너 실행

```sh
docker run -i -t --name java-8-rsa-demo java-8-rsa-demo
```

#### 컨테이너 안 Java 8에서 암호화

```sh
root@24c74cacf8b4:/workspace# ./mvnw compile

root@24c74cacf8b4:/workspace# ./_run.sh Try 1
key=ABCDE^5cefca01-ca6a-480b-a9b1-1cbd145e5f27^2026-12-25T22:54:18+09:00
gram=S5Gz5ZC_OSIgbQdRi7a5GFqNtEsH4gaKSbGAu6rBlwEmGMjQxSoap-9tu9VZH7FoVduCjH4B4MmHP9I-7f4NLzFrQrC5Z0v8AJfLQIxYGEHinl3T3LYvuMHCAhdrH0YC4h3dil7iRR13NI5JMcXiXzxtp2JpfYfhoFl-Y7b1kpg-oUn0MDzyPkU6wFia0PK2QHych_eLunSiQNo4z0Yb3-Uc7oDYyBqv4urhecGZlPtKzq0Os_lHbSDprSfhIwLVcUdIf9627jrD9h-4UmSYhR16L_19uYLAS5PU-5Q82dtV_94DF33ZMBkHc4S8zeL6dtxZ-WRKJvN6MKG1TRyc8g
```

#### Java 21에서 복호화

```sh
$ ./_run.sh Try 2 ABCDE^5cefca01-ca6a-480b-a9b1-1cbd145e5f27^2026-12-25T22:54:18+09:00 S5Gz5ZC_OSIgbQdRi7a5GFqNtEsH4gaKSbGAu6rBlwEmGMjQxSoap-9tu9VZH7FoVduCjH4B4MmHP9I-7f4NLzFrQrC5Z0v8AJfLQIxYGEHinl3T3LYvuMHCAhdrH0YC4h3dil7iRR13NI5JMcXiXzxtp2JpfYfhoFl-Y7b1kpg-oUn0MDzyPkU6wFia0PK2QHych_eLunSiQNo4z0Yb3-Uc7oDYyBqv4urhecGZlPtKzq0Os_lHbSDprSfhIwLVcUdIf9627jrD9h-4UmSYhR16L_19uYLAS5PU-5Q82dtV_94DF33ZMBkHc4S8zeL6dtxZ-WRKJvN6MKG1TRyc8g
key=ABCDE^5cefca01-ca6a-480b-a9b1-1cbd145e5f27^2026-12-25T22:54:18+09:00
cid=ABCDE
sid=5cefca01-ca6a-480b-a9b1-1cbd145e5f27
ts=2026-12-25T22:54:18+09:00
```

#### 컨테이너 정리

```sh
docker ps -a

docker rm 3632542ab75b
```

#### 컨테이너 이미지 삭제

```sh
docker rmi java-8-rsa-demo:latest
```

:wq