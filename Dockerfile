FROM eclipse-temurin:8-jdk

ENV JAVA_HOME=/opt/java/openjdk
ENV PATH="${JAVA_HOME}/bin:${PATH}"

WORKDIR /workspace

COPY . /workspace

RUN chmod +x ./mvnw

CMD ["/bin/bash"]