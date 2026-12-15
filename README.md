# Festival Raízes — Sistema de Gerenciamento de Ingressos

## Sobre o projeto

Projeto acadêmico desenvolvido na disciplina de Estrutura de Dados, utilizando Java, com o objetivo de simular o gerenciamento de ingressos e o controle de entrada de participantes do Festival Raízes.

O sistema implementa duas estruturas de dados: Árvore Binária de Busca (ABB) e Árvore AVL, permitindo armazenar, organizar, consultar e gerenciar ingressos, além de comparar o desempenho das duas estruturas.

## Funcionalidades

- Carregamento de ingressos por arquivos de texto.
- Venda de ingressos na portaria.
- Validação e controle de check-in.
- Cancelamento de ingressos não utilizados.
- Consulta de ingressos por intervalo de códigos.
- Painel de acompanhamento com informações do festival.
- Relatórios de público por setor e dia.
- Comparação de altura, quantidade de comparações e rotações entre ABB e AVL.

## Estruturas de Dados e conceitos aplicados

- Árvore Binária de Busca (ABB).
- Árvore AVL e balanceamento automático.
- Inserção, busca e remoção de elementos.
- Rotações simples à esquerda e à direita.
- Rotações duplas à esquerda e à direita.
- Manipulação de arquivos.
- Programação Orientada a Objetos.

## Tecnologias utilizadas

- Java
- Visual Studio Code

## Organização do projeto

- `Main.java`: execução do sistema e menu de funcionalidades.
- `ABB.java`: implementação da Árvore Binária de Busca.
- `AVL.java`: implementação da Árvore AVL.
- `Node.java`: estrutura dos nós das árvores.
- `Ingresso.java`: representação dos dados dos ingressos.
- `dados/`: arquivos utilizados para carregar os ingressos.
- `projeto2_exemplos/`: arquivos de entrada e saídas esperadas para testes.
- `Relatorio_Projeto2_Festival_Raizes.pdf`: documentação acadêmica do projeto.

## Como executar

1. Tenha o Java JDK instalado.
2. Clone ou baixe este repositório.
3. Abra a pasta do projeto no terminal.
4. Compile os arquivos:

```bash
javac *.java
```

5. Execute o programa:

```bash
java Main
```

6. Ao selecionar a opção de carregamento de arquivo, informe o caminho do arquivo desejado, por exemplo:

```text
dados/ingressos_teste.txt
```

## Objetivo acadêmico

O projeto teve como foco aplicar os conceitos de Estrutura de Dados na resolução de um problema prático, explorando as diferenças entre uma Árvore Binária de Busca e uma Árvore AVL, especialmente em relação ao balanceamento e à eficiência das operações.

Projeto desenvolvido em equipe como parte das atividades acadêmicas da graduação em Sistemas de Informação.
