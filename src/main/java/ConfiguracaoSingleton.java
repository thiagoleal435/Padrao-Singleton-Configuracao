import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class ConfiguracaoSingleton {
    private static final Path ARQUIVO_CONFIGURACAO = Path.of("configuracao.properties");

    private final JogoConfig configuracao;

    private ConfiguracaoSingleton() {
        this.configuracao = carregarConfiguracao();
    }

    public static ConfiguracaoSingleton getInstance() {
        return Holder.INSTANCE;
    }

    public JogoConfig getConfiguracao() {
        return configuracao;
    }

    private static JogoConfig carregarConfiguracao() {
        Properties propriedades = new Properties();
        try (InputStream arquivo = Files.newInputStream(ARQUIVO_CONFIGURACAO)) {
            propriedades.load(arquivo);
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Nao foi possivel ler o arquivo " + ARQUIVO_CONFIGURACAO.toAbsolutePath(), e);
        }

        return new JogoConfig(
                lerLong(propriedades, "AppId"),
                lerTexto(propriedades, "UserName"),
                lerTexto(propriedades, "Language"),
                lerBooleano(propriedades, "Offline"),
                lerBooleano(propriedades, "AutoDLC"),
                lerLong(propriedades, "BuildId"),
                lerTexto(propriedades, "DLCName"),
                lerBooleano(propriedades, "UpdateDB"),
                lerTexto(propriedades, "Signature"),
                lerTexto(propriedades, "WindowInfo"),
                lerTexto(propriedades, "LVWindowInfo"),
                lerTexto(propriedades, "ApplicationPath"),
                lerTexto(propriedades, "WorkingDirectory"),
                lerBooleano(propriedades, "WaitForExit"),
                lerBooleano(propriedades, "NoOperation"));
    }

    private static String lerTexto(Properties propriedades, String chave) {
        String valor = propriedades.getProperty(chave);
        if (valor == null) {
            throw new IllegalStateException("Propriedade obrigatoria ausente: " + chave);
        }
        return valor;
    }

    private static long lerLong(Properties propriedades, String chave) {
        try {
            return Long.parseLong(lerTexto(propriedades, chave));
        } catch (NumberFormatException e) {
            throw new IllegalStateException("Valor numerico invalido para a propriedade: " + chave, e);
        }
    }

    private static boolean lerBooleano(Properties propriedades, String chave) {
        String valor = lerTexto(propriedades, chave);
        if ("1".equals(valor)) {
            return true;
        }
        if ("0".equals(valor)) {
            return false;
        }
        throw new IllegalStateException("A propriedade " + chave + " deve ser 0 ou 1");
    }

    private static class Holder {
        // O carregamento ocorre na primeira chamada e a inicializacao da classe e segura entre threads.
        private static final ConfiguracaoSingleton INSTANCE = new ConfiguracaoSingleton();
    }
}
