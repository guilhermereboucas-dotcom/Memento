import java.util.ArrayList;
import java.util.List;

public class HistoricoDocumento {

    private List<MementoDocumento> historico = new ArrayList<>();

    public void salvarVersao(MementoDocumento memento) {
        historico.add(memento);
    }

    public MementoDocumento recuperarVersao(int indice) {
        if (indice >= 0 && indice < historico.size()) {
            return historico.get(indice);
        }

        return null;
    }
}