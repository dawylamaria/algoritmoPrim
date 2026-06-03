# Algoritmo de Prim — Árvore Geradora Mínima (MST)

## 1. Como o algoritmo funciona?

O algoritmo de **Prim** constrói uma **Árvore Geradora Mínima (Minimum Spanning Tree — MST)** para um grafo **conexo**, **não direcionado** e **ponderado**. Uma MST é um subconjunto de arestas que:

- Conecta **todos** os vértices do grafo;
- **Não forma ciclos** (é uma árvore);
- Possui o **menor peso total possível** entre todas as árvores geradoras.

### Passo a passo

1. **Inicialização:** escolhe-se um vértice de partida arbitrário (no nosso código, o vértice `0`). Ele recebe `chave = 0`, e todos os outros recebem `chave = ∞`. Um vetor `naMst[]` registra quais vértices já pertencem à árvore.
2. **Seleção gulosa:** a cada iteração, escolhe-se o vértice fora da MST que possui a **menor chave** (`encontrarMenorChave`). Esse é o vértice mais barato para ser anexado à árvore.
3. **Inclusão na MST:** o vértice escolhido é marcado em `naMst[u] = true`.
4. **Relaxamento das arestas:** para cada vizinho `v` de `u` que ainda não está na árvore, se o peso da aresta `(u, v)` for **menor** que `chave[v]`, atualizam-se:
   - `chave[v] = grafo[u][v]` (novo menor peso conhecido para alcançar `v`);
   - `pai[v] = u` (registra que a melhor forma de conectar `v` é por `u`).
5. **Repetição:** repete-se até que todos os `V` vértices estejam na MST (totalizando `V-1` arestas).

A árvore final é representada pelo vetor `pai[]`.

---

## 2. Qual técnica de projeto é utilizada e por quê?

**Técnica:** **Algoritmo Guloso (Greedy)**.

**Por quê?** Em cada passo, o algoritmo escolhe **localmente** a melhor opção disponível — a aresta de menor peso que conecta a árvore atual a um novo vértice — **sem reconsiderar decisões passadas**. A propriedade do **corte** (Cut Property) garante que essa escolha local nunca compromete a solução ótima global: a aresta mais leve que cruza qualquer corte do grafo pertence a alguma MST. Por isso a estratégia gulosa, aqui, produz a solução **comprovadamente ótima**.

---

## 3. Complexidade

| Implementação | Estrutura usada | Complexidade de tempo | Complexidade de espaço |
|---|---|---|---|
| Versão deste código | Matriz de adjacência + vetor `chave[]` | **O(V²)** | O(V²) |


### 3.1 Contagem passo a passo das operações do Prim

Vamos percorrer o código e **contar exatamente** quantas operações cada parte executa.

#### (a) Inicialização das estruturas
```java
Arrays.fill(chave, INFINITO);     // preenche V posições
Arrays.fill(naMst, false);        // preenche V posições
chave[0] = 0;                     // 1 atribuição
pai[0] = -1;                      // 1 atribuição
```
- `Arrays.fill` percorre o vetor inteiro → **V operações** cada.
- As atribuições finais: **2 operações** constantes.
- **Custo da inicialização: 2V + 2 ≈ O(V)**.

#### (b) Laço principal `for (contador = 0; contador < V - 1; contador++)`
- Este laço executa **exatamente V-1 vezes**, porque construímos uma árvore com V-1 arestas (uma MST tem sempre `|V|-1` arestas).
- Dentro dele, dois blocos significativos executam a cada iteração:

##### (b.1) Função `encontrarMenorChave(...)`
```java
for (int v = 0; v < V; v++) {
    if (!naMst[v] && chave[v] < min) { ... }
}
```
- Um único `for` que vai de 0 até V-1 → **V iterações**.
- Dentro: comparações e atribuições simples → **O(1)** cada.
- **Custo da função: V × O(1) = O(V)**.

##### (b.2) Atualização das chaves dos vizinhos
```java
for (int v = 0; v < V; v++) {
    if (grafo[u][v] != 0 && !naMst[v] && grafo[u][v] < chave[v]) { ... }
}
```
- Outro `for` de tamanho V → **V iterações**.
- Dentro: condições e atribuições → **O(1)** cada.
- **Custo: V × O(1) = O(V)**.

##### Custo total **por iteração** do laço principal
`O(V) + O(V) = 2V operações ≈ O(V)`

#### (c) Custo total do laço principal
`(V - 1) × 2V = 2V² - 2V`

#### (d) Impressão da MST
```java
for (int i = 1; i < V; i++) { System.out.println(...); }
```
- V-1 iterações de impressão → **O(V)**.

#### (e) Somando absolutamente tudo
```
Inicialização:    2V + 2
Laço principal:   2V² - 2V
Impressão:        V - 1
─────────────────────────
TOTAL:            2V² + V + 1
```

---

### 3.2 Aplicando as regras do Big-O

Pegamos a expressão exata: **`2V² + V + 1`**.

1. **Descartar constantes multiplicativas**: `2V² → V²`.
2. **Descartar termos menores**: `V` e `1` são desprezíveis diante de `V²`.
   - Para V = 100: `V² = 10.000` e `V = 100` (1% de V²).
   - Para V = 10.000: `V² = 100 milhões` e `V = 10.000` (0,01% de V²).

> **Conclusão:** o custo do algoritmo de Prim com matriz é **O(V²)**.

---


### Quando usar
- Grafos **densos** (muitas arestas, `E ≈ V²`): a versão O(V²) é simples e competitiva.
- Quando o grafo é **conexo** e **não direcionado**.
- Quando todas as arestas têm pesos **conhecidos antecipadamente**.

### Limitações (quando NÃO funciona bem)
- **Não funciona em grafos desconexos** — não há MST possível, apenas uma floresta geradora mínima (que pode ser obtida com Kruskal).
- **Grafos direcionados:** Prim não se aplica diretamente. Para arborescência mínima em digrafos, usa-se o algoritmo de **Edmonds (Chu-Liu)**.
- **Grafos esparsos** (`E` muito menor que `V²`): a versão com matriz fica ineficiente; deve-se usar a versão com fila de prioridade.
- **Pesos negativos:** funciona normalmente (diferente de Dijkstra), pois Prim não acumula custos ao longo de caminhos, apenas compara pesos individuais.

---

## 4. Exemplo de aplicação real

**Projeto de redes de telecomunicações / elétricas / hidráulicas.**

Imagine uma empresa que precisa conectar **10 bairros** a uma rede de fibra óptica. Existem várias rotas possíveis entre cada par de bairros, e cada rota tem um custo (distância, terreno, escavação). A empresa deseja:

- Que **todos os bairros fiquem conectados** à rede;
- Que o **custo total de cabeamento seja o menor possível**.

Modelando os bairros como vértices e as possíveis rotas como arestas ponderadas, o algoritmo de Prim retorna exatamente o **conjunto de cabos a serem instalados** que conecta todos os bairros com o **menor custo total**.

Outras aplicações:
- **Distribuição de água, gás e energia elétrica.**
- **Projeto de circuitos eletrônicos** (minimizar trilhas em placas).
- **Clusterização hierárquica** em aprendizado de máquina (variantes da MST).
- **Roteamento em redes de computadores** com requisitos de baixa redundância.

---

## 5. Como compilar e executar

```bash
javac Prim.java
java Prim
```

### Saída esperada
```
Arvore Geradora Minima (MST) gerada pelo algoritmo de Prim:
Aresta   Peso
0 - 1    2
1 - 2    3
0 - 3    6
1 - 4    5
```

Soma total dos pesos: **2 + 3 + 6 + 5 = 16**.
