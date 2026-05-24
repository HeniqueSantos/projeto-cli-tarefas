# ✓ CLI de Tarefas

Aplicação de gerenciamento de tarefas via terminal feita em **Java puro**, sem frameworks.

Projeto desenvolvido como parte do aprendizado de Java antes de entrar no ecossistema Spring Boot.

---

## Sobre o projeto

O CLI de Tarefas permite criar, listar e concluir tarefas diretamente pelo terminal. Toda a interação acontece via menu interativo com entrada do usuário.

---

## Funcionalidades

- Adicionar tarefa com título personalizado
- Listar todas as tarefas com status (pendente/concluída)
- Concluir tarefa pelo ID
- Menu em loop contínuo até o usuário sair
- Tratamento de erros para entradas inválidas

---

## Conceitos praticados

| Conceito | Onde aparece |
|---|---|
| Classes e objetos | `Tarefas.java` |
| Encapsulamento | `private` + getters + `isConcluida()` |
| Contador estático | `private static int contador` |
| Collections | `ArrayList<Tarefas>` |
| Streams | `.filter()`, `.map()`, `.forEach()` |
| Lambdas | `t -> t.getId() == opcao` |
| Optional | `.findFirst().ifPresent()` |
| Scanner | Leitura de input do terminal |
| try/catch | Tratamento de `InputMismatchException` |
| Loop com condição | `while (opcao != 0)` |
| Switch moderno | `case 1 -> método()` |

---

## Estrutura

```
projeto-cli-tarefas/
├── Main.java       # ponto de entrada e menu interativo
└── Tarefas.java    # entidade com id, titulo e concluida
```

---

## Como rodar

### Pré-requisitos

- [JDK 21+](https://adoptium.net/)
- IntelliJ IDEA, VS Code com extensão Java, ou terminal

### IntelliJ IDEA

1. Abra o IntelliJ → **Open** → selecione a pasta do projeto
2. Clique com botão direito em `src` → **Mark Directory as → Sources Root**
3. Abra `Main.java` → clique no botão ▶ ao lado do `main`

### Terminal

```bash
# Compilar
javac -d out Main.java Tarefas.java

# Rodar
cd out
java Main
```

---

## Exemplo de uso

```
1 - Adicionar tarefa
2 - Listar tarefas
3 - Concluir tarefa
0 - Sair

> 1
Nome da Tarefa : Estudar Streams
Criado com sucesso!

> 1
Nome da Tarefa : Fazer exercício
Criado com sucesso!

> 2
------------
Tarefas
1 - Estudar Streams | concluido : false
2 - Fazer exercício | concluido : false
------------

> 3
Qual tarefa deseja concluir?
1-Estudar Streams
2-Fazer exercício
Digite o id da tarefa para concluir ou 0 para sair
> 1
Tarefa concluida!
```

---

## Próximos passos

Este projeto é a **Fase 1** de um roadmap de estudos. As próximas fases são:

- **Fase 2** — Reescrever como API REST com Spring Boot + PostgreSQL
- **Fase 3** — Adicionar autenticação com Spring Security + JWT
- **Fase 4** — Frontend em React consumindo a API

---

## Autor

Desenvolvido durante o aprendizado de Java como primeiro projeto prático.
