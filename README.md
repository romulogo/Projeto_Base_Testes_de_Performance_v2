# Projeto Base – Testes de Performance

Este projeto tem como objetivo demonstrar a construção, execução e análise de testes de performance
utilizando uma aplicação REST containerizada, JMeter, InfluxDB, Grafana, Docker e Kubernetes.

Resumo de entregaveis:
```bash
1 Código da aplicação → PASTA app-java
```
```bash
2 Plano de testes JMeter (.jmx) → jmeter\plan\Health-Test.jmx
```
```bash
3 Arquivos Docker → app-java\Dockerfile → app-java\docker-compose.yml
```
```bash
4 Arquivos Kubernetes → app-java/k8s
```
```bash
5 Dashboard do Grafana (JSON ou documentado) → grafana\health-test-dashboard.json
```

O projeto está dividido em duas documentações principais:

## 📌 Documentações

### ▶️ 1. Build e Execução Local
Contém o passo a passo para:
- Build da aplicação
- Execução local via Docker
- Execução via Docker Compose
- Deploy no Kubernetes
- Testes básicos de validação

➡️ Acesse: [BUILD_AND_RUN.md](./BUILD_AND_RUN.md)

---

### ▶️ 2. Explicação do Projeto e Análise dos Testes
Contém:
- Arquitetura do projeto
- Decisões técnicas
- Construção da aplicação
- Estratégia de testes de performance
- Análise das métricas coletadas (tempo médio, percentil 95, throughput e taxa de erro)
- Uso do Grafana para observabilidade

➡️ Acesse: [PROJECT_EXPLANATION_AND_ANALYSIS.md](./PROJECT_EXPLANATION_AND_ANALYSIS.md)

---

## 🛠️ Tecnologias Utilizadas

- Java 21 (Spring Boot)
- Apache JMeter
- InfluxDB
- Grafana
- Docker e Docker Compose
- Kubernetes (cluster local)

---

## 📂 Estrutura do Projeto (resumo)

```text
app-java/
├── src/
├── Dockerfile
├── docker-compose.yml
├── k8s/
├── grafana/
├── Jmeter/
└── pom.xml
```