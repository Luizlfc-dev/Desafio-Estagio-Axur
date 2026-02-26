# HTML Depth Analyzer

Este projeto é uma ferramenta de linha de comando desenvolvida em Java para analisar a estrutura de páginas HTML e identificar o conteúdo de texto localizado no nível mais profundo da árvore de elementos.

O desafio faz parte do processo seletivo para o estágio de Engenharia de Software na Axur.

## 📖 Minha Jornada neste Processo Seletivo

Minha trajetória até este desafio técnico foi marcada por um intenso processo de aprendizado e evolução. Desde o primeiro contato com o material institucional da **Axur**, percebi que a empresa não busca apenas desenvolvedores que escrevam código, mas sim engenheiros que prezam pela excelência e sustentabilidade do software.

Ao explorar o blog de engenharia da Axur e notar as citações a obras fundamentais como **Clean Code** (Robert C. Martin), **TDD** (Kent Beck) e **Domain-Driven Design** (Eric Evans), decidi utilizar o tempo de espera entre as etapas para mergulhar nesses conceitos.

O que antes eram noções superficiais tornaram-se pilares práticos durante o desenvolvimento deste desafio.

* **Aplicação Prática:** Implementar este analisador usando **TDD** e **Pilha** (Stack) foi a oportunidade perfeita para consolidar o conhecimento adquirido sobre código limpo e separação de responsabilidades.
* **Evolução:** Este processo seletivo, por si só, já foi uma etapa de grande crescimento na minha formação como graduando em Ciência da Computação, elevando meu critério de qualidade para o que considero um "código pronto".

Independentemente do resultado, a experiência de alinhar meu modo de pensar à visão de engenharia da Axur já transformou minha forma de enxergar o desenvolvimento de software.

## 🚀 Decisões de Design e Engenharia

### 1. Estruturas de Dados e Algoritmos (O Coração da Solução)
A escolha da estrutura de dados foi o ponto decisivo para a resolução deste desafio, unindo os requisitos técnicos com o conteúdo que venho aprimorando na disciplina de **Estrutura de Dados (EDA)**:

* **A Pilha (Stack) como Validador Hierárquico:** Como o HTML é uma linguagem de marcação aninhada, utilizei uma **Pilha (LIFO - Last In, First Out)** para gerenciar a abertura e o fechamento das tags.
* **Rastreamento de Escopo:** Ao encontrar uma tag de abertura, ela é empilhada (`push`).
* **Validação de Integridade (Bônus):** Ao encontrar uma tag de fechamento, verificamos se ela corresponde ao topo da pilha (`peek`). Se houver divergência, se a pilha estiver vazia ou se restarem tags ao final do processamento, o sistema retorna `malformed HTML`.
* **Cálculo de Profundidade:** A profundidade de qualquer trecho de texto é determinada diretamente pelo tamanho atual da pilha (`tagStack.size()`).
* **Conexão Acadêmica:** A lógica aplicada assemelha-se a algoritmos clássicos como o **Casamento de Delimitadores** (usado para validar parênteses e diamantes `<>`), garantindo que o software identifique corretamente o nível mais profundo.
* **Eficiência Algorítmica:** O processamento foi projetado para ser **O(n)**, onde cada linha é percorrida uma única vez, garantindo alta performance mesmo em documentos extensos.

### 2. Domain-Driven Design (DDD)
A estrutura foi dividida em camadas de responsabilidade para facilitar a manutenção e testabilidade:
-   **Domain (HtmlParser):** Contém a lógica de negócio pura (processamento da pilha e cálculo de profundidade).
-   **Infrastructure (HtmlService):** Lida com a comunicação de rede (HttpURLConnection) e entrada de dados.
-   **Application (HtmlAnalyzer):** Orquestra o fluxo entre o serviço e o domínio, servindo como ponto de entrada da CLI.

### 3. Test-Driven Development (TDD)
O desenvolvimento foi guiado por testes unitários (JUnit 5) para garantir a robustez em diversos cenários:
-   Sucesso com múltiplos níveis de profundidade.
-   Identificação de empates (retornando o primeiro trecho encontrado).
-   Detecção de HTML malformado (tags não fechadas ou fechadas incorretamente).
-   Tratamento de erros de conexão (`URL connection error`).

## 🛠️ Tecnologias Utilizadas

-   **Java 17:** Utilizando apenas bibliotecas nativas do JDK.
-   **Maven:** Para gestão de dependências de teste e automação.
-   **JUnit 5:** Para garantir a integridade do código através de testes automatizados.

## 📋 Como Executar

### Pré-requisitos
-   JDK 17

### Compilação e Execução
Como o projeto foi consolidado em um arquivo único para atender rigorosamente aos requisitos de compilação do desafio:

```bash
# Para compilar:
javac HtmlAnalyzer.java

# Para executar:
java HtmlAnalyzer [http://hiring.axreng.com/internship/example1.html](http://hiring.axreng.com/internship/example1.html)