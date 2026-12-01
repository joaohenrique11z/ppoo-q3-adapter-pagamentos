# Questão 3 — Pagamentos (Padrão Adapter)

Solução da Questão 3 da Lista Avaliativa II de **Padrões de Projetos Orientados a Objetos (IFPE Campus Belo Jardim)**.

## Problema
Integrar o e-commerce (já acoplado à interface `MPay` do MercadoPapo em ~100 classes) ao novo provedor PayPal (que exige `PPay`), sem alterar o código legado nem as interfaces de terceiros.

## Onde o Padrão Adapter está implementado
- **`src/MPayToPPayAdapter.java`**: implementa a interface alvo `PPay` e encapsula uma instância de `MPay`, traduzindo nomes de métodos, formatos (`cardExpMonth` + `cardExpYear` ↔ `cardExpMonthDate`) e tipos (`Short` ↔ `Integer` no CVV).
- **`src/MPay.java`**, **`src/MpayImpl.java`**, **`src/PPay.java`**: arquivos originais de `pagamento.zip` preservados intactos.
- **`src/Main.java`**: demonstração contendo o método obrigatório `testPPay(PPay pp)`.

## Como compilar e executar
```bash
javac -d out src/*.java
java -cp out Main
```

## Registro de uso de IA e ajustes
Todo o passo a passo sugerido pela IA, os prompts utilizados e os ajustes realizados pela dupla estão documentados diretamente no histórico de commits (`git log`).
