
import java.util.HashMap;
import java.util.Map;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetTime;
import java.time.ZoneOffset;
import java.time.OffsetDateTime;
import java.util.Date;
import java.util.Calendar;
import java.time.Duration;
import java.time.Period;
import java.util.Optional;
import java.util.Comparator;
import java.time.format.DateTimeFormatter;

public class Main {

    public static void main(String[] args) {

        // 1. Cadastro das partidas

        BigDecimal valorIngresso = new BigDecimal("40.00");
        Map<Integer, Partida> partidas = new HashMap<>();

        partidas.put(1, new Partida(
            1,
            "Flamengo",
            "Fluminense",
            LocalDate.of(2027, 3, 15),
            LocalTime.of(16, 30),
            "Maracanã",
            valorIngresso,
            StatusPartida.AGENDADA
        ));

        partidas.put(2, new Partida(
            2,
            "Vitória",
            "Bahia",
            LocalDate.of(2027, 3, 18),
            LocalTime.of(16, 30),
            "Barradão",
            valorIngresso,
            StatusPartida.AGENDADA
        ));

        partidas.put(3, new Partida(
            3,
            "Internacional",
            "Grêmio",
            LocalDate.of(2027, 3, 21),
            LocalTime.of(16, 30),
            "Beira-Rio",
            valorIngresso,
            StatusPartida.AGENDADA
        ));

        // 2. Exibir partidas e calcular faturamento

        BigDecimal quantidadeIngressos = new BigDecimal("1000");
        BigDecimal faturamentoTotal = BigDecimal.ZERO;

        for (Partida jogo : partidas.values()) {

            System.out.println(jogo);

            BigDecimal faturamentoPartida =
                valorIngresso.multiply(quantidadeIngressos);

            faturamentoTotal =
                faturamentoTotal.add(faturamentoPartida);
        }

        System.out.println(
            "Faturamento previsto: R$ " + faturamentoTotal
        );

        // 3. Trabalhando com LocalTime

        LocalTime horarioPartida = LocalTime.of(16, 30);

        if (horarioPartida.isAfter(LocalTime.now())) {
            System.out.println("A partida ainda acontecerá!");
        }

        // 4. Trabalhando com LocalDateTime

        LocalDateTime partida = LocalDateTime.of(
            2027, 3, 15, 16, 30
        );

        if (partida.isAfter(LocalDateTime.now())) {
            System.out.println("Partida futura!");
        }

        // 5. Trabalhando com OffsetTime

        OffsetTime horarioBrasilia = OffsetTime.of(
            16, 30, 0, 0,
            ZoneOffset.of("-03:00")
        );

        System.out.println(horarioBrasilia);

        OffsetTime horarioConvertido =
            horarioBrasilia.withOffsetSameInstant(ZoneOffset.UTC);

        System.out.println(horarioConvertido);

        // 6. Trabalhando com OffsetDateTime

        OffsetDateTime partidaBrasilia = OffsetDateTime.of(
            2027, 3, 15,
            16, 30, 0, 0,
            ZoneOffset.of("-03:00")
        );

        OffsetDateTime partidaUTC =
            partidaBrasilia.withOffsetSameInstant(ZoneOffset.UTC);

        System.out.println(partidaUTC);

        // 7. Trabalhando com Date

        Date dataAtual = new Date();

        System.out.println(dataAtual);

        // 8. Trabalhando com Calendar

        Calendar calendario = Calendar.getInstance();

        calendario.set(2027, Calendar.MARCH, 15, 16, 30, 0);
        calendario.set(Calendar.MILLISECOND, 0);

        System.out.println(calendario.getTime());

        // 9. Trabalhando com Duration

        LocalDateTime agora = LocalDateTime.now();

        LocalDateTime partidaFutura = LocalDateTime.of(
            2027, 3, 15, 16, 30
        );

        Duration tempoRestante =
            Duration.between(agora, partidaFutura);

        System.out.println(tempoRestante.toDays());
        System.out.println(tempoRestante.toHours());
        System.out.println(tempoRestante.toMinutes());

        if (!tempoRestante.isNegative()) {

            System.out.println(
                "Faltam " + tempoRestante.toHours() + " horas."
            );

        } else {

            System.out.println(
                "A partida já deveria ter começado."
            );
        }

        // 10. Trabalhando com Period

        LocalDate inicio = LocalDate.of(2027, 3, 15);

        LocalDate fim = LocalDate.of(2027, 6, 20);

        Period intervalo = Period.between(inicio, fim);

        System.out.println(intervalo.getYears());
        System.out.println(intervalo.getMonths());
        System.out.println(intervalo.getDays());

        // 11. Buscando partida com Optional

        Optional<Partida> resultado = buscarPartida(partidas, 1);

        if (resultado.isPresent()) {

            System.out.println(resultado.get());

        } else {

            System.out.println("Partida não encontrada!");
        }

        // 12. Exibindo todas as partidas com Streams

        partidas.values().stream()
            .forEach(System.out::println);

        // 13. Encontrando partidas em uma data específica

        LocalDate dataConsulta = LocalDate.of(2027, 3, 15);

        partidas.values().stream()
            .filter(p -> p.getData().isEqual(dataConsulta))
            .forEach(System.out::println);

        // 14. Encontrando partidas futuras

        partidas.values().stream()
            .filter(p -> p.getDataHora().isAfter(agora))
            .forEach(System.out::println);

        // 15. Ordenando partidas por data e horário

        partidas.values().stream()
            .sorted(Comparator.comparing(Partida::getDataHora))
            .forEach(System.out::println);

        // 16. Filtrando partidas agendadas

        partidas.values().stream()
            .filter(p -> verificarSituacao(p) == StatusPartida.AGENDADA)
            .forEach(System.out::println);

        // 17. Construindo relatório com StringBuilder

        StringBuilder agenda = new StringBuilder();

        DateTimeFormatter formatoData =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

        DateTimeFormatter formatoHora =
            DateTimeFormatter.ofPattern("HH:mm");

        agenda.append("===== AGENDA ESPORTIVA =====\n\n");

        partidas.values().stream()
            .sorted(Comparator.comparing(Partida::getDataHora))
            .forEach(p -> {

                agenda.append(p.getTimeCasa())
                    .append(" x ")
                    .append(p.getTimeVisitante())
                    .append("\n");

                agenda.append("Data: ")
                    .append(p.getData().format(formatoData))
                    .append("\n");

                agenda.append("Horário: ")
                    .append(p.getHorario().format(formatoHora))
                    .append("\n");

                agenda.append("Local: ")
                    .append(p.getLocal())
                    .append("\n");

                agenda.append("Status: ")
                    .append(verificarSituacao(p))
                    .append("\n\n");
            });

        System.out.println(agenda);

        // 18. Verificando a situação das partidas

        for (Partida jogo : partidas.values()) {

            System.out.println(
                jogo.getTimeCasa() + " x " +
                jogo.getTimeVisitante()
            );

            System.out.println(verificarSituacao(jogo));
        }
    }

    // Método para buscar partida

    public static Optional<Partida> buscarPartida(
        Map<Integer, Partida> partidas, Integer id) {

        return Optional.ofNullable(partidas.get(id));
    }

    // Método para verificar situação da partida

    public static StatusPartida verificarSituacao(Partida partida) {

        LocalDateTime agora = LocalDateTime.now();

        LocalDateTime inicio = partida.getDataHora();

        LocalDateTime fim = inicio.plusHours(2);

        if (agora.isBefore(inicio)) {

            return StatusPartida.AGENDADA;

        } else if (agora.isBefore(fim)) {

            return StatusPartida.EM_ANDAMENTO;

        } else {

            return StatusPartida.FINALIZADA;
        }
    }
}
