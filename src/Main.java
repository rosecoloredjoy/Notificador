public class Main {

    public static void main(String [] args) throws Exception {
        Rss teste = new Rss();
        teste.uri = "https://news.google.com/rss/search?q=show+Belo+Horizonte&hl=pt-BR&gl=BR&ceid=BR:pt-419";
        teste.get(teste.uri);


    }
}