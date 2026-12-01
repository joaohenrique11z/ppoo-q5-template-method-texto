# Questão 5 — Processador de Textos (Padrão Template Method)

Solução da Questão 5 da Lista Avaliativa II de **Padrões de Projetos Orientados a Objetos (IFPE Campus Belo Jardim)**.

## Problema
Unificar e simplificar duas classes com estrutura algorítmica idêntica (`TudoMaiuscula` e `TudoMinuscula`), eliminando duplicação de código e implementando os métodos deixados em branco (`TODO`).

## Onde o Padrão Template Method está implementado
- **`src/ProcessadorTexto.java`**: classe abstrata que define o método template `public final String converterTexto(String entrada)` fixando a ordem dos passos (`extrairCaracteres` → `converterCaracteres` → `juntarCaracteres`), mantendo as etapas comuns na superclasse e delegando a etapa variável via `protected abstract char[] converterCaracteres(char[] chars)`.
- **`src/TudoMaiuscula.java`** e **`src/TudoMinuscula.java`**: subclasses concretas que implementam exclusivamente a transformação dos caracteres.

## Como compilar e executar
```bash
javac -d out src/*.java
java -cp out Main
```

## Registro de uso de IA e ajustes
Todo o passo a passo sugerido pela IA, os prompts utilizados e os ajustes realizados pela dupla estão documentados diretamente no histórico de commits (`git log`).
