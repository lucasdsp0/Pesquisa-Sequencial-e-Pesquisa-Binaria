import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.NoSuchElementException;

public class BuscaBinaria<T extends Comparable<T>> implements IBuscador<T> {
    private T[] dados;
    private int comparacoes;
    private LocalDateTime inicio, termino;
    private Comparator<T> comparador;

	@Override
    public long getComparacoes() {
        return comparacoes;
    }

    @Override
    public double getTempo() {
        return Duration.between(inicio, termino).toNanos();
    }

    @Override
    public T buscar(T dado) {

        T encontrado;

        comparacoes = 0;
        inicio = LocalDateTime.now();

        encontrado = buscar(dados, 0, dados.length -1);

        termino = LocalDateTime.now();
        
        if (encontrado == null){
            throw new NoSuchElementException("O elemento não foi encontrado");
        }

        return encontrado;

    }
    private T buscar(T dado, int posInicio, int posFim){

        int meio;
        int comparacao;

        if (posFim < posInicio){
            return null;
        }

        meio = (posInicio + posFim)/2;
        comparacoes++;
        comparacao = comparador.compare(dados[meio], dado);
        
        if(comparacao == 0){
            return dados[meio];
        }else if (comparacao < 0){
            return buscar(dado, meio + 1, posFim);
        }else{
            return buscar(dado, posInicio, meio -1);
        }
    }
}