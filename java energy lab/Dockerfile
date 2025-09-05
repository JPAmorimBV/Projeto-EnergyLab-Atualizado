# Estágio 1: Build com o Maven
# Usamos uma imagem oficial do Maven para compilar o projeto e gerar o .war
FROM maven:3.8-openjdk-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Estágio 2: Execução com o Tomcat
# Usamos uma imagem oficial do Tomcat para servir a aplicação
FROM tomcat:9.0-jdk17-temurin
# Remove o conteúdo padrão do Tomcat para evitar conflitos
RUN rm -rf /usr/local/tomcat/webapps/*
# Copia o arquivo .war gerado no estágio de build para a pasta de webapps do Tomcat
# O Tomcat irá fazer o deploy automaticamente
COPY --from=build /app/target/WebProjetoEnergyLab-0.0.1-SNAPSHOT.war /usr/local/tomcat/webapps/ROOT.war

# Expõe a porta padrão do Tomcat
EXPOSE 8080