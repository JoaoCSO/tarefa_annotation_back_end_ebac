package leitura;

import anotacoes.Tabela;
import modelos.Cliente;

public class LeitorAnotacao {
    public static void main(String[] args) {
        Class<?> classe = Cliente.class;

        if (classe.isAnnotationPresent(Tabela.class)) {
            Tabela tabela = classe.getAnnotation(Tabela.class);
            System.out.println("Nome da tabela: " + tabela.value());
        } else {
            System.out.println("A anotação @Tabela não está presente.");
        }
    }
}
