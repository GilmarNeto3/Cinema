import java.time.LocalDateTime;
import java.util.List;

public class Sessao {
    private LocalDateTime horario;
    private Filme filme;
    private Sala sala;
    private List<Ingresso> ingressos;

    public Sessao() {}

    public Sessao(LocalDateTime horario, Filme filme, Sala sala, List<Ingresso> ingressos) {
        this.horario = horario;
        this.filme = filme;
        this.sala = sala;
        this.ingressos = ingressos;
    }

    public LocalDateTime getHorario() { return horario; }
    public void setHorario(LocalDateTime horario) { this.horario = horario; }

    public Filme getFilme() { return filme; }
    public void setFilme(Filme filme) { this.filme = filme; }

    public Sala getSala() { return sala; }
    public void setSala(Sala sala) { this.sala = sala; }

    public List<Ingresso> getIngressos() { return ingressos; }
    public void setIngressos(List<Ingresso> ingressos) { this.ingressos = ingressos; }
}
