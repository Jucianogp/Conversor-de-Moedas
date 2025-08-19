# Conversor de Moedas - Java Console

## Descrição
Este projeto é um conversor de moedas que utiliza a ExchangeRate API para obter taxas de câmbio em tempo real e permite ao usuário converter valores entre diferentes moedas no terminal.

## Tecnologias
- Java 11+
- API: ExchangeRate-API
- Gson 2.10.1
- Console Java (sem interface gráfica)

## Como executar

1. Clone o repositório
2. Instale as dependências (Gson via Maven ou .jar)
3. Configure sua API KEY no arquivo `ApiClient.java`
4. Compile e execute o `mvn compile exec:java`

## Moedas disponíveis
- USD → BRL
- EUR → BRL
- BRL → USD
- BRL → EUR
- GBP → BRL
- BRL → GBP
