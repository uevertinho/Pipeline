package application;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Program {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(3, 4, 5, 10, 7);

        //map é uma operação intermediária que transforma a lista
        //vai pegar cada elemento x da minha lista e vai transformar
        //em outro elemento conforme eu definir na expressão lambda
        //ex: x * 10
        //gerando outra stream onde cada elemento dessa outra stream
        //vai ser o elemento original * 10
        Stream<Integer> st1 = list.stream().map(x -> x * 10);
        //toArray é uma operação terminal
        System.out.println(Arrays.toString(st1.toArray()));

        //reduce pega o elemento neutro da sua operação
        //depois uma função que recebe dois argumentos
        //e gera um resultado, no caso aqui a função de soma
        //reduce também é uma operação terminal
        int sum = list.stream().reduce(0, (x,y) -> x + y);
        System.out.println("Sum: " + sum);

        //filter filtra a lista, dou um predicado
        //e com base nele, vai ser gerado uma nova stream
        //contendo apenas os elementos que satisfaçam o predicado
        List<Integer> newList = list.stream()
                .filter(x -> x % 2 == 0)
                .map(x -> x * 10)
                .toList();
        System.out.println(Arrays.toString(newList.toArray()));
    }
}
