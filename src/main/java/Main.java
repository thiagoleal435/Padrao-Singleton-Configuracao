public class Main {
    public static void main(String[] args) {
        JogoConfig configuracao = ConfiguracaoSingleton.getInstance().getConfiguracao();
        System.out.println("Configuracao do jogo:");
        System.out.println(configuracao);

        System.out.println();
        System.out.println("Acesso individual: idioma=" + configuracao.getLanguage());
    }
}
