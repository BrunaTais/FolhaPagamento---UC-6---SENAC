# 👥 Sistema de RH e Folha de Pagamento - Herança e Polimorfismo em Java

Este projeto consiste no desenvolvimento de um módulo de Recursos Humanos (RH) para controle de folha de pagamento, aplicando conceitos avançados de **Programação Orientada a Objetos (POO)** em Java, especificamente **Herança, Classes Abstratas e Polimorfismo**.

🎯 **Resultado:** Nota Máxima (A) obtida nesta atividade prática.

---

## 📝 Contexto do Projeto
O objetivo do sistema é gerenciar as informações e os pagamentos de diferentes tipos de colaboradores de uma empresa. O cenário exige o tratamento de dois perfis de funcionários com regras de remuneração distintas:
1. **Funcionários Assalariados**: Recebem um valor fixo mensal.
2. **Funcionários Horistas**: Recebem com base nas horas trabalhadas multiplicadas pelo valor da hora.

O desafio central foi unificar o gerenciamento desses dois tipos em uma **única lista**, aplicando os conceitos de polimorfismo para calcular os pagamentos e aplicar aumentos de forma dinâmica.

---

## 🛠️ Arquitetura do Sistema e Estrutura de Classes

O projeto foi modelado utilizando o NetBeans com foco em encapsulamento rígido e reutilização de código:

* **`Funcionario` (Classe Abstrata)**: Classe mãe que reúne os dados comuns a todos os colaboradores (Nome, CPF, Endereço, Telefone e Setor). Possui o método abstrato `calcularPagamento()` e a regra comum para aplicação de aumento percentual.
* **`Assalariado` (Classe Derivada / Herança)**: Herda de `Funcionario` e adiciona o atributo de salário mensal, sobrescrevendo o método de cálculo para retornar esse valor fixo.
* **`Horista` (Classe Derivada / Herança)**: Herda de `Funcionario` e adiciona os atributos de horas trabalhadas e valor da hora, sobrescrevendo o método para calcular o pagamento dinamicamente ($horas \times valor$).
* **Classe Principal (`Main`)**: 
  * Implementa uma **estrutura de repetição** para cadastrar uma lista unificada de até 10 funcionários.
  * Exibe os dados e o contracheque de cada um.
  * Aplica um aumento percentual geral informado pelo usuário e atualiza a folha de pagamento em tempo real na tela.

---

## 💻 Conceitos Praticados e Avaliados
* **Hierarquia de Classes e Herança**: Criação de classes filhas que herdam atributos e comportamentos da classe mãe.
* **Classes e Métodos Abstratos**: Definição de contratos que obrigam as classes filhas a implementarem suas próprias regras de negócio.
* **Polimorfismo**: Capacidade de armazenar objetos de tipos diferentes (`Assalariado` e `Horista`) em um único array/lista de `Funcionario` e chamar o método correto de pagamento em tempo de execução.
* **Encapsulamento**: Uso rigoroso de modificadores de acesso privados (`private`) e métodos seletores/modificadores (`getters` e `setters`).
* **Estruturas de Repetição e Coleções**: Manipulação de listas e loops para processamento em lote de dados.
