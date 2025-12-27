# Build e Execução Local do Projeto

Este documento descreve o passo a passo para realizar o build da aplicação
e executar o projeto localmente utilizando Docker e Kubernetes.

---

## ✅ Pré-requisitos

Antes de iniciar, é necessário ter instalado:

- Java 21
- Maven 3.9+
- Docker
- Docker Compose
- Kubernetes local (Docker Desktop)
- kubectl

---

## 🔨 Build da Aplicação

Acesse o diretório da aplicação:

```bash
cd app-java
```

---

## Execute o build:

```bash
mvn clean package -DskipTests
```

Ao final do processo, o arquivo JAR será gerado em:

```bash
target/app-java-1.0.0.jar
```

---

## 🐳 Execução via Docker

Build da imagem Docker

```bash
docker build -t app-java:1.0.0
```

Execução do container

```bash
docker run -p 8080:8080 app-java:1.0.0
```

Validação

Acesse no navegador ou via curl:

http://localhost:8080/health

Resposta esperada:

HTTP 200 – health is ok

Eventualmente HTTP 503 – health is busy (comportamento proposital)

---

## 🐳 Execução via Docker Compose

Na raiz do projeto:

```bash
docker compose up -d --build
```

Este comando irá subir:

Aplicação

InfluxDB

Grafana

Serviços expostos
Serviço	Porta
Aplicação	8080
InfluxDB	8086
Grafana	3000

---

## ☸️ Deploy no Kubernetes

Aplicar manifests

```bash
kubectl apply -f k8s/deployment.yaml
kubectl apply -f k8s/service.yaml
```

Verificar pods
kubectl get pods

Verificar service
kubectl get svc

🔍 Teste rápido no Kubernetes
kubectl port-forward service/app-java 8080:80


Depois acesse:

http://localhost:8080/health