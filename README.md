# 🧮 Projeto: Cálculo de Salário Líquido 
# Exercício da aula de Lógica e Algoritmos, desenvolvido em português estruturado e também em Java.

Este projeto tem como objetivo calcular o **salário líquido** de um funcionário com base em informações como horas trabalhadas, valor da hora e número de dependentes.  
O programa realiza os cálculos do **salário bruto**, **INSS**, **IRRF** e **salário líquido**, exibindo os percentuais e valores de desconto detalhadamente.

---

## 📋 Descrição do Problema

O programa deve ler:

- Nome do funcionário  
- Número de horas mensais trabalhadas  
- Valor da hora  
- Quantidade de dependentes  

### 🧾 Fórmula do Salário Bruto

---

## 💰 Cálculo do INSS

| Faixa Salarial (R$)                | Alíquota | Parcela a Deduzir |
|------------------------------------|-----------|-------------------|
| Até 1.518,00                       | 7,5%      | -                 |
| De 1.518,01 até 2.793,88           | 9%        | 22,77             |
| De 2.793,89 até 4.190,83           | 12%       | 106,60            |
| De 4.190,84 até 8.157,41           | 14%       | 190,42            |

> 💡 O valor máximo de desconto do INSS é **R$ 951,63**.

---

## 🧮 Cálculo do IRRF

Antes de calcular o IRRF, é preciso deduzir:

### 🧾 Tabela do IRRF

| Base de Cálculo Mensal (R$)        | Alíquota | Parcela a Deduzir |
|------------------------------------|-----------|-------------------|
| Até 2.259,20                       | Isento    | 0,00              |
| De 2.259,21 até 2.828,65           | 7,5%      | 169,44            |
| De 2.828,66 até 3.751,05           | 15%       | 381,44            |
| De 3.751,06 até 4.664,68           | 22,5%     | 662,77            |
| Acima de 4.664,68                  | 27,5%     | 896,00            |

> 💡 Dedução por dependente: **R$ 189,59**


## 🧪 Teste seu projeto
🔗 [calculadorafacil.com.br](https://www.calculadorafacil.com.br)

---

## 💻 Tecnologias Utilizadas
- **Java 17**
- **Paradigma de Programação Orientada a Objetos (POO)**
- Entrada de dados via **Scanner**



---

