

# ⚽ Sistema de Calendário e Agenda Esportiva

Projeto desenvolvido em Java com o objetivo de praticar o gerenciamento de datas, horários e eventos esportivos, utilizando diferentes classes da API de datas e horários, Collections e recursos da programação orientada a objetos.

O sistema permite cadastrar partidas, consultar informações, organizar uma agenda esportiva e realizar cálculos relacionados aos horários e ao faturamento previsto dos jogos.

## 🎯 Objetivos

- Praticar o uso das classes de datas e horários do Java.
- Compreender as diferenças entre datas locais, horários e fusos horários.
- Trabalhar com Collections para armazenar e organizar partidas.
- Aplicar `Optional` em buscas que podem não retornar resultados.
- Utilizar Streams para filtrar e ordenar informações.
- Realizar cálculos com `Duration`, `Period` e `BigDecimal`.
- Desenvolver métodos para automatizar a verificação da situação das partidas.

## ⚙️ Funcionalidades

- Cadastro de partidas com informações sobre:
  - Identificação;
  - Times participantes;
  - Data e horário;
  - Local da partida;
  - Valor do ingresso;
  - Status do evento.
- Armazenamento das partidas utilizando `HashMap`.
- Consulta de partidas por identificador.
- Exibição da agenda esportiva.
- Filtragem de partidas por data.
- Identificação de partidas futuras.
- Ordenação cronológica dos jogos.
- Filtragem por status da partida.
- Cálculo do faturamento previsto com ingressos.
- Cálculo do tempo restante até uma partida.
- Verificação automática da situação de uma partida, considerando uma duração estimada de duas horas.

## 🧰 Tecnologias e recursos utilizados

**Linguagem:**
- Java

**Classes e recursos da linguagem:**
- `HashMap` e `Map`;
- `Optional`;
- `BigDecimal`;
- `LocalDate`;
- `LocalTime`;
- `LocalDateTime`;
- `OffsetTime`;
- `OffsetDateTime`;
- `Date` e `Calendar`;
- `Duration`;
- `Period`;
- `DateTimeFormatter`;
- `Comparator`;
- Streams e expressões lambda;
- Enum;
- Métodos e classes.

## 📂 Estrutura do projeto

```text
SistemaCalendarioEsportivo/
│
├── src/
│   ├── Main.java
│   ├── Partida.java
│   └── StatusPartida.java
│
└── README.md
```

**Descrição dos arquivos:**

- `Main.java`: contém o método principal, a execução do programa e os exemplos de utilização dos recursos estudados.
- `Partida.java`: representa uma partida esportiva e armazena suas informações.
- `StatusPartida.java`: enum responsável por definir os possíveis estados de uma partida.

## ▶️ Como executar

1. Clone este repositório:

```bash
git clone URL_DO_REPOSITORIO
```

2. Abra o projeto em uma IDE compatível com Java, como IntelliJ IDEA, Eclipse ou VS Code.

3. Certifique-se de que o JDK esteja instalado e configurado.

4. Execute o arquivo `Main.java`.

## 📅 Exemplo de utilização

O programa utiliza partidas fictícias para demonstrar o funcionamento do sistema.

| Partida | Data | Horário | Local |
|---|---|---|---|
| Flamengo x Fluminense | 15/03/2027 | 16:30 | Maracanã |
| Vitória x Bahia | 18/03/2027 | 16:30 | Barradão |
| Internacional x Grêmio | 21/03/2027 | 16:30 | Beira-Rio |

Considerando 1.000 ingressos vendidos por partida, com valor unitário de R$ 40,00, o sistema calcula um faturamento previsto de R$ 120.000,00.

## 📚 Conhecimentos praticados

Este exercício permitiu aprofundar o conhecimento sobre o tratamento de datas e horários em Java, especialmente por meio da API `java.time`.

Também foram praticados conceitos importantes, como:

- Diferenças entre `LocalDate`, `LocalTime` e `LocalDateTime`;
- Representação de horários com fusos utilizando `OffsetTime` e `OffsetDateTime`;
- Comparação e manipulação de datas;
- Cálculos de intervalos com `Duration` e `Period`;
- Formatação de datas com `DateTimeFormatter`;
- Armazenamento e consulta de objetos com `Map`;
- Organização e filtragem de dados com Streams;
- Tratamento de resultados opcionais com `Optional`.

## 🚀 Possíveis melhorias futuras

- Implementar um menu interativo para o usuário.
- Permitir o cadastro, edição e exclusão de partidas.
- Adicionar validação para evitar partidas duplicadas.
- Implementar busca por nome dos times e intervalo de datas.
- Permitir diferentes durações para cada partida.
- Armazenar os dados em um banco de dados.
- Desenvolver uma interface gráfica ou versão web.

---

**Status do projeto:** Concluído — exercício de aprendizagem.

**Objetivo principal:** consolidar conhecimentos de Java por meio de um sistema prático relacionado ao calendário e à organização de eventos esportivos.