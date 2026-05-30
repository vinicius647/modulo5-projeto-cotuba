package br.com.unipds;

import java.nio.file.Path;
import java.util.List;

public interface GenerateEBookStrategy {

    void generate(List<String> listaHtml, Path arquivoDeSaida);

}
