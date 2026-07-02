# LinkedIn Analyzer 🚀

Projeto desenvolvido em **Java** para simular funcionalidades de uma rede social semelhante ao LinkedIn utilizando **Teoria dos Grafos** e algoritmos clássicos de busca.

## 📖 Sobre o projeto

O sistema representa uma rede de usuários como um grafo, onde:

- Cada usuário é um vértice.
- Cada conexão é uma aresta.
- O peso da aresta representa o nível de afinidade entre dois usuários.

Com isso, é possível realizar diversas análises sobre a rede.

---

## ✨ Funcionalidades

- 👥 Sugestão de conexões por amigos em comum.
- 📏 Cálculo do grau de separação entre usuários.
- 🎯 Busca da rota de maior afinidade utilizando o algoritmo de Dijkstra.
- 🗺️ Identificação de sub-redes isoladas.

---

## 🛠️ Tecnologias utilizadas

- Java
- Estrutura de Dados
- Grafos
- Algoritmo de Dijkstra
- Busca em Largura (BFS)
- Collections Framework

---

## 📁 Estrutura do projeto

```
linkedin-analyzer-java/
│
├── src/
│   ├── Grafo.java
│   ├── LinkedInAnalyzer.java
│   └── LinkedInApp.java
│
├── README.md
└── .gitignore
```

---

## ▶️ Como executar

Compile os arquivos:

```bash
javac src/*.java
```

Execute o programa:

```bash
java -cp src LinkedInApp
```

---

## 📌 Exemplo de saída

```
Sugestões de conexões

Ana
 ↓

Eduardo

Graus de separação

Ana → Fernanda = 2

Melhor rota

Ana → Bruno → Eduardo → Fernanda

Sub-redes

[Ana, Bruno, Carlos, Daniela, Eduardo, Fernanda]

[Gabriel, Hugo]

[Igor, Juliana]
```

---

## 📚 Conceitos aplicados

- Grafos
- Dijkstra
- Busca em Largura (BFS)
- Filas
- HashMap
- PriorityQueue
- List
- Set
- Collections

---

## 👨‍💻 Autores

- Alexandre Tavares da Silva Filho
- Rafael Olimpio Maia dos Santos