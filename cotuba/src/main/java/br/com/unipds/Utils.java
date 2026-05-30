package br.com.unipds;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;

public class Utils {

    private Utils() {
    }

    public static Path getPathMD(String pathMDFiles) {
        Path diretorioDosMD;

        if (pathMDFiles != null) {
            diretorioDosMD = Paths.get(pathMDFiles);
            if (!Files.isDirectory(diretorioDosMD)) {
                throw new IllegalArgumentException(pathMDFiles + " não é um diretório.");
            }
        } else {
            diretorioDosMD = Paths.get("");
        }

        return diretorioDosMD;
    }

    public static Path getPathBook(String pathBookFiles, String formato) throws IOException {

        Path arquivoDeSaida;

        if (pathBookFiles != null) {
            arquivoDeSaida = Paths.get(pathBookFiles);
        } else {
            arquivoDeSaida = Paths.get("book." + formato.toLowerCase());
        }

        if (Files.isDirectory(arquivoDeSaida)) {
            // deleta arquivos do diretório recursivamente
            Files.walk(arquivoDeSaida).sorted(Comparator.reverseOrder())
                    .map(Path::toFile).forEach(File::delete);
        } else {
            Files.deleteIfExists(arquivoDeSaida);
        }

        return arquivoDeSaida;
    }

}
