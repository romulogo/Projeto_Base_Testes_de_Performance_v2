# Explicação do Projeto e Análise dos Testes de Performance

Este documento descreve a arquitetura do projeto, as decisões técnicas adotadas,
a construção da aplicação sob teste (SUT), a estratégia de testes de performance
e a análise das métricas coletadas durante a execução dos testes.

---

## 1. Arquitetura da Solução

A arquitetura do projeto é composta pelos seguintes componentes:

- **Aplicação REST**  
  API desenvolvida em Java com Spring Boot, responsável por responder às requisições HTTP.

- **JMeter**  
  Ferramenta utilizada para gerar carga na aplicação e coletar métricas de performance.

- **InfluxDB**  
  Banco de dados de séries temporais utilizado para armazenar as métricas geradas pelo JMeter.

- **Grafana**  
  Ferramenta de visualização responsável por exibir dashboards com as métricas coletadas.

- **Docker**  
  Utilizado para containerizar a aplicação e os serviços auxiliares.

- **Kubernetes**  
  Utilizado para orquestrar a aplicação em um cluster local, simulando um ambiente de produção.

Fluxo de dados:
```bash
JMeter → InfluxDB → Grafana
↓
API REST
```

---

## 2. Aplicação Sob Teste (SUT)

A aplicação sob teste é uma API REST simples desenvolvida em Java 21 utilizando Spring Boot.

### 2.1 Endpoint Implementado

Foi implementado o endpoint:

```text
GET /health
```

Comportamento:

Retorna HTTP 200 com a mensagem health is ok na maioria das requisições.

A cada 30 chamadas, retorna HTTP 503 com a mensagem health is busy.

Esse comportamento foi implementado propositalmente para simular:

Cenários normais de operação

Situações de indisponibilidade momentânea

Esse padrão é útil para observar métricas como taxa de erro e impacto no tempo de resposta.

---

## 3. Containerização com Docker

A aplicação foi containerizada utilizando Docker, permitindo sua execução de forma isolada
e reproduzível em qualquer ambiente.

Além da aplicação, também foram utilizados containers para:

InfluxDB

Grafana

A execução local pode ser feita tanto via containers individuais quanto via Docker Compose,
facilitando o setup do ambiente completo.

---

## 4. Execução em Kubernetes

A aplicação foi implantada em um cluster Kubernetes local (Docker Desktop).

## 4.1 Deployment

O Deployment foi configurado com:

2 réplicas da aplicação

Probes de liveness e readiness

Definição de requests e limits de CPU e memória

Essas configurações simulam boas práticas utilizadas em ambientes produtivos,
garantindo maior estabilidade e controle de recursos.

## 4.2 Service

Foi criado um Service do tipo ClusterIP para expor a aplicação internamente
no cluster Kubernetes.

---

## 5. Estratégia de Testes de Performance

Os testes de performance foram executados utilizando Apache JMeter.

## 5.1 Configuração do Test Plan

O plano de testes contém:

Thread Group com configuração de usuários e ramp-up

HTTP Request Sampler apontando para o endpoint /health

Backend Listener configurado para envio de métricas ao InfluxDB

## 5.2 Métricas Coletadas

Durante a execução dos testes, foram coletadas as seguintes métricas:

Tempo médio de resposta

Percentil 95

Throughput (requisições por intervalo)

Taxa de erro

As métricas foram armazenadas no InfluxDB como séries temporais.

---

## 6. Visualização e Análise das Métricas (Grafana)

As métricas coletadas foram visualizadas no Grafana por meio de um dashboard dedicado.

<img src="grafana\image.png"/>

## 6.1 Painéis Criados

O dashboard contém os seguintes painéis:

Tempo médio de resposta

Percentil 95

Throughput

Taxa de erro

## 6.2 Análise dos Resultados

Tempo médio
Apresenta picos devido ao envio de métricas em lote pelo JMeter, comportamento esperado
quando se utiliza Backend Listener.

Percentil 95
Permite avaliar o tempo de resposta para a maioria das requisições, sendo um indicador
mais confiável que a média em cenários de carga.

Throughput
Demonstra a capacidade da aplicação em processar requisições dentro do intervalo analisado.

Taxa de erro
Os erros observados correspondem ao comportamento intencional do endpoint,
que retorna HTTP 503 a cada 30 requisições.

Esses resultados confirmam que a aplicação responde conforme esperado
e que o ambiente de observabilidade está corretamente configurado.