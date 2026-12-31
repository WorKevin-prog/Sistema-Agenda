import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Partida {
    private Integer id;
    private String timeCasa;
    private String timeVisitante;
    private LocalDate data;
    private LocalTime horario;
    private String local;
    private BigDecimal valorIngresso;
    private StatusPartida status;

    public Partida(Integer id, String timeCasa, String timeVisitante, LocalDate data, LocalTime horario, String local, BigDecimal valorIngresso, StatusPartida status) {
        this.id = id;
        this.timeCasa = timeCasa;
        this.timeVisitante = timeVisitante;
        this.data = data;
        this.horario = horario;
        this.local = local;
        this.valorIngresso = valorIngresso;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public String getTimeCasa() {
        return timeCasa;
    }

    public String getTimeVisitante() {
        return timeVisitante;
    }

    public LocalDate getData() {
        return data;
    }

    public LocalTime getHorario() {
        return horario;
    }

    public String getLocal() {
        return local;
    }

    public BigDecimal getvalorIngresso() {
        return valorIngresso;
    }

    public StatusPartida geStatusPartida() {
        return status;
    }

    public LocalDateTime getDataHora() {
        return LocalDateTime.of(data, horario);
    }

    @Override
    public String toString() {
        return id + " | " + timeCasa + " x " + timeVisitante
            + " | " + data + " " + horario
            + " | " + local
            + " | R$ " + valorIngresso
            + " | " + status;
    }
    }