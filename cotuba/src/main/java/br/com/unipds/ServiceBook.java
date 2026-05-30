package br.com.unipds;

import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.HelpFormatter;
import org.apache.commons.cli.ParseException;

import java.nio.file.Path;

public class ServiceBook {

    public int generateBook(String[] args) {
        var cmdLineFactory = new CommandLineFactor();
        var ajuda = new HelpFormatter();
        CommandLine cmd;

        try {
            cmd = cmdLineFactory.factory(args);
        } catch (ParseException e) {
            System.err.println(e.getMessage());
//            ajuda.printHelp("cotuba", options);
            return 1;
        }

        boolean modoVerboso = false;

        try {
            String formato = getFormato(cmd);
            Path diretorioDosMD = Utils.getPathMD(cmd.getOptionValue("dir"));
            Path arquivoDeSaida = Utils.getPathBook(cmd.getOptionValue("output"), formato);

            modoVerboso = cmd.hasOption("verbose");

            GenerateEBookStrategy generateBook = switch (formato) {
                case "pdf" -> new PdfStrategy();
                case "epub" -> new EpubStrategy();
                default -> throw new IllegalArgumentException("Formato do ebook inválido: " + formato);
            };

            var listHtml = RenderizadorMarkdown.renderizar(diretorioDosMD);

            generateBook.generate(listHtml, arquivoDeSaida);

            return 0;

        } catch (Exception ex) {
            System.err.println(ex.getMessage());
            if (modoVerboso) {
                System.err.println();
                ex.printStackTrace();
            }
            return 1;
        }
    }

    private static String getFormato(CommandLine cmd) {
        String formato;
        String nomeDoFormatoDoEbook = cmd.getOptionValue("format");

        if (nomeDoFormatoDoEbook != null) {
            formato = nomeDoFormatoDoEbook.toLowerCase();
        } else {
            formato = "pdf";
        }
        return formato;
    }
}
