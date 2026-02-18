# Desafio: Componentes e Injeção de Dependência

Este repositório contém a resolução do desafio proposto no capítulo de **Componentes e Injeção de Dependência** do curso **Formação Desenvolvedor Moderno** (Módulo Back end) da [DevSuperior](https://devsuperior.com.br).

## 📝 Sobre o Desafio

O objetivo é criar um sistema em **Java** com **Spring Boot** para calcular o valor total de um pedido, aplicando regras de negócio de desconto e frete. O foco principal é exercitar a criação de componentes (`@Service`) e o desacoplamento através da injeção de dependência.

### Regras de Negócio

O cálculo do valor total do pedido consiste em:
1. Aplicar o desconto ao valor básico do pedido.
2. Adicionar o valor do frete.

#### Tabela de Frete

A regra para cálculo do frete é baseada no **valor básico** do pedido (sem desconto):

| Valor básico do pedido (sem desconto) | Frete |
|--- |--- |
| Abaixo de R$ 100.00 | R$ 20.00 |
| De R$ 100.00 até R$ 200.00 (exclusive) | R$ 12.00 |
| R$ 200.00 ou mais | Grátis |

## 🏗️ Estrutura do Projeto

A solução foi implementada seguindo a arquitetura de camadas e serviços proposta:

### Entidade
*   **Order**: Representa os dados do pedido.
    *   `code` (Integer): Código do pedido.
    *   `basic` (Double): Valor básico.
    *   `discount` (Double): Porcentagem de desconto.

### Componentes (Serviços)
*   **ShippingService**: Responsável pela lógica do frete.
    *   Método: `shipment(Order order): double`
*   **OrderService**: Responsável por calcular o total do pedido. Depende do `ShippingService`.
    *   Método: `total(Order order): double`

> **Nota:** A injeção de dependência é gerenciada pelo Spring Framework através da anotação `@Service` e `@Autowired` (ou injeção via construtor).

## 💻 Tecnologias Utilizadas

*   Java
*   Spring Boot
*   Maven

## 📊 Exemplos de Execução

O programa executa os cenários abaixo e imprime o resultado no **log do terminal**.

### Exemplo 1
**Entrada:**
- Código: 1034
- Valor Básico: 150.00
- Desconto: 20.0%

**Saída no Console:**
```bash
Pedido código 1034
Valor total: R$ 132.00
