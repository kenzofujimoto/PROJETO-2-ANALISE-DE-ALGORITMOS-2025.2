---
marp: true
paginate: true
theme: default
class: lead
math: mathjax
title: "Análise Matemática e Algorítmica do Sistema de Penalidades - ICPC"
author: |
  EDUARDO GOUVÊA - 10441853  
  KENZO FUJIMOTO - 10223991  
  LUAN FREIRE - 10364170  
  NICOLAS LACERDA - 10425260
---

# Análise Matemática e Algorítmica do Sistema de Penalidades – ICPC

### Universidade Presbiteriana Mackenzie  
Faculdade de Computação e Informática (FCI)

Barueri – 2025

**Integrantes:**  
EDUARDO GOUVÊA - 10441853 | KENZO FUJIMOTO - 10223991  
LUAN FREIRE - 10364170 | NICOLAS LACERDA - 10425260

---

# Roteiro

- O Problema e suas regras  
- Modelagem Matemática  
- Demonstração e Interpretação  
- Implementação e Análise  
- Conclusão e Complexidade

---

# O Problema e Regras

**Contexto:** O diretor do ICPC quer alterar o valor da “Penalidade por Erro” ($EP$).  
**Valor padrão:** $EP = 20$  
**Objetivo:** Encontrar o intervalo de $EP$ que mantém o ranking original.

**Regras:**
1. Quem resolve mais problemas vence.  
2. Se empatar, vence quem tem **menor penalidade total**.

Nosso foco está na Regra 2.

---

# Estrutura da Entrada e Saída

**Entrada:**
- $T$ times ($2 \le T \le 100$), $P$ problemas ($1 \le P \le 10$)
- Cada submissão: `A/S`  
  - `A`: Tentativas (0–100)  
  - `S`: Tempo (1–300) ou “-” se não resolvido

**Saída:**  
Dois inteiros: `LimiteInferior LimiteSuperior`  
Se o limite superior for infinito, imprimir `"*"`

---

# **Exemplo:**
```
Entrada:
3 2
1/- 2/15
2/53 1/17
1/70 1/20

Saída:
20 20
```

---

# Modelagem Matemática e Estratégia

**Fórmula Fundamental:**  
$$P = TP + EP \cdot FA$$

- $TP$: Soma dos tempos resolvidos  
- $FA$: Soma dos erros

Logo,  
$$P_i = a_i \cdot EP + b_i$$  
onde cada equipe forma uma **reta** no plano.

---

# Interseções e Mudança de Ranking

O ranking muda apenas quando duas retas se cruzam:
$$a_i \cdot EP + b_i = a_j \cdot EP + b_j$$

Resolvendo para $EP$:
$$EP = \frac{b_j - b_i}{a_i - a_j}$$

A estratégia é calcular todas as interseções e pegar as mais próximas de 20 — uma abaixo e uma acima.

---

![width:750px](https://i.imgur.com/XyGvxJU.png)

---

# Exemplo Prático (Saída: 20 20)

**Equipe 2:** `2/53 1/17` → $TP=70$, $FA=2$  
**Equipe 3:** `1/70 1/20` → $TP=90$, $FA=1$  

$$
P_2 = 70 + 2(20) = 110 \quad P_3 = 90 + 1(20) = 110
$$

Empate:  
$$EP = \frac{90 - 70}{2 - 1} = 20$$  
Ranking só se mantém em $EP=20$ → **Saída: 20 20**

---

# Implementação (Java)

```java
class Equipe {
    int id, TP, FA, acertos;
}
HashMap<Integer, List<Equipe>> grupos;
```
- **Chave:** nº de acertos  
- **Valor:** lista de equipes com aquele total

```java
Comparator.comparingInt(e -> e.TP + e.FA * 20);
```
Usado para ordenar as equipes no ranking base (EP=20).

---

# Loop Principal

```java
for (int i = 0; i < list.size() - 1; i++) {
    double ep = (list.get(j).TP - list.get(i).TP) / 
                (double)(list.get(i).FA - list.get(j).FA);
}
```
Atualiza limites com `Math.min()` e `Math.max()`.

**Etapas principais:**
1. Ler e agrupar times  
2. Ordenar por penalidade base  
3. Calcular interseções e limites

---

# Análise de Complexidade

| Etapa | Descrição | Complexidade |
|-------|------------|---------------|
| 1 | Leitura e parsing | $O(T \cdot P)$ |
| 2 | Agrupamento (HashMap) | $O(T)$ |
| 3 | Ordenação | $O(T \log T)$ |
| 4 | Cálculo dos limites | $O(T)$ |

Como $P \le 10$, a complexidade é dominada pela ordenação:

$$O(T \log T)$$

---

# Análise Assintótica Completa

| Tipo | Expressão | Interpretação |
|------|------------|----------------|
| O(n) | $O(T \log T)$ | Limite superior |
| Ω(n) | $\Omega(T)$ | Leitura obrigatória |
| Θ(n) | $\Theta(T \log T)$ | Crescimento real médio |
| Melhor caso | $\Omega(T)$ | Dados já ordenados |
| Pior caso | $O(T \log T)$ | Todos os times no mesmo grupo |

---

# Conclusão

- O problema é de **geometria analítica**, não apenas simulação.  
- Cada equipe → uma **reta linear**.  
- O ranking muda em pontos de **interseção**.  
- O algoritmo é eficiente:  
  $$O(T \log T)$$

---