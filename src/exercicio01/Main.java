package exercicio01;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Candidato> lista = new ArrayList<>();
        lista.add(new Candidato("Murilanches", 6.5, 15));
        lista.add(new Candidato("Tutu", 9.9, 5));
        lista.add(new Candidato("Kahcete", 5.3, 1));
        lista.add(new Candidato("Matsu", 9.9, 20));

        Comparator<Candidato> criterio = Comparator.comparing(Candidato::getNotaTecnica)
                .thenComparing(Candidato::getAnosExperiencia).reversed();

        lista.sort(criterio);

        lista.forEach(candidato -> System.out.println(candidato));
    }
}
