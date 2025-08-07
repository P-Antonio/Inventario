FROM eclipse-temurin:17-jdk as builder
LABEL authors="pleon"

#Direcctorio de tabajo dentro del contenedor
WORKDIR /root

#Copiar el archivo jar al contenedor
COPY . .
RUN ./mvnw dependency:go-offline
RUN ./mvnw clean package -DskipTests

#=============
# Etapa de ejecucion
# ============

FROM eclipse-temurin:17-jdk

WORKDIR /root

COPY --from=builder /root/target/*.jar root.jar
#Purto en la que la aplicacion escucha
EXPOSE 8080

ENV JAVA_OPTS=""

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar root.jar"]