public class Main {

    public static void main(String[] args) {

        Documento documento = new Documento(
                "Relatório",
                "Conteúdo inicial do documento",
                "Guilherme",
                "Versão 1"
        );

        HistoricoDocumento historico = new HistoricoDocumento();

        System.out.println("ESTADO INICIAL");
        documento.exibirDocumento();

        System.out.println("SALVANDO PRIMEIRA VERSÃO");
        historico.salvarVersao(documento.salvar());

        System.out.println("ALTERANDO DOCUMENTO");
        documento.editarConteudo(
                "Conteúdo após primeira alteração",
                "Versão 2"
        );

        documento.exibirDocumento();

        System.out.println("SALVANDO SEGUNDA VERSÃO");
        historico.salvarVersao(documento.salvar());

        System.out.println("FAZENDO NOVA ALTERAÇÃO");
        documento.editarConteudo(
                "Conteúdo totalmente modificado",
                "Versão 3"
        );

        documento.exibirDocumento();

        System.out.println("RESTAURANDO VERSÃO ANTERIOR");
        documento.restaurar(historico.recuperarVersao(1));

        documento.exibirDocumento();

        System.out.println("RESTAURANDO VERSÃO MAIS ANTIGA");
        documento.restaurar(historico.recuperarVersao(0));

        documento.exibirDocumento();
    }
}