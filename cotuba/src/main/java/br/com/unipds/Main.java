package br.com.unipds;

public class Main {

    void main(String[] args) {
        var exitCode = executar(args);
        if (exitCode != 0) {
            System.exit(exitCode);
        }
    }

    int executar(String[] args) {
        return  new ServiceBook().generateBook(args);
    }
}