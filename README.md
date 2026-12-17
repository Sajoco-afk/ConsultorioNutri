# 🥗 Sistema de Agendamento - Consultório de Nutrição

## 📌 Sobre o projeto

O **ConsultorioNutricionista** é um sistema desktop desenvolvido em Java com o objetivo de auxiliar no gerenciamento de pacientes e agendamentos de consultas em um consultório de nutrição.

O projeto utiliza a biblioteca Swing para a criação das interfaces gráficas e arquivos `.txt` para armazenar os dados dos pacientes.

## 🚀 Funcionalidades

- **Cadastro de pacientes:** permite registrar nome, CPF, telefone e data da consulta.
- **Identificação de pacientes:** informa se a pessoa já é paciente do consultório.
- **Listagem de pacientes:** apresenta os pacientes cadastrados em uma tabela.
- **Exclusão de pacientes:** permite remover registros selecionados.
- **Armazenamento de dados:** salva as informações em um arquivo de texto (`pacientes.txt`).
- **Interface gráfica:** janelas e botões desenvolvidos com Java Swing.

## 🛠️ Tecnologias utilizadas

- Java
- Java Swing
- Apache NetBeans IDE
- Arquivos de texto (`.txt`)

## 📂 Estrutura do projeto

- `Agendamento.java` – Tela principal do sistema e listagem de pacientes.
- `Cadastro.java` – Tela de cadastro de pacientes.
- `Paciente.java` – Classe responsável pelos dados dos pacientes.
- `ArquivoPaciente.java` – Responsável por salvar, carregar e atualizar os registros.
- `Consulta.java` – Tela relacionada à finalização das consultas.

## ▶️ Como executar o projeto

1. Abra o Apache NetBeans IDE.
2. Importe ou abra o projeto `ConsultorioNutricionista`.
3. Aguarde o carregamento das dependências.
4. Localize a classe `Agendamento.java`.
5. Execute o projeto utilizando a opção **Run Project**.

## 💾 Armazenamento

Os dados dos pacientes são armazenados no arquivo `pacientes.txt`, permitindo que os registros permaneçam disponíveis após fechar o sistema.

## 🎯 Objetivo acadêmico

Este projeto foi desenvolvido com o propósito de praticar conceitos fundamentais da programação Java, incluindo:

- Programação orientada a objetos (POO).
- Criação de interfaces gráficas.
- Manipulação de arquivos.
- Listas e coleções (`ArrayList`).
- Manipulação de tabelas (`DefaultTableModel`).
- Eventos e ações de botões.

---

**Desenvolvido como projeto de aprendizagem em Java.**
