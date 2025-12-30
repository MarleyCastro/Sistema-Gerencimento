package sistemagerenciamento;

import javax.swing.JOptionPane;

public class SistemaGerenciamento {

    public static void main(String[] args) {

        String titulo = "Sistema Empresarial";
        JOptionPane.showMessageDialog(
                null,
                "BEM VINDO AO SISTEMA DE GERENCIAMENTO",
                titulo,
                1);

        // CADASTRO DO USUÁRIO
        titulo = "Cadastro do Usuário";

        String cadNome = "";
        String cadEmail = "";
        String cadSenha = "";

        while (cadEmail.equals("") && cadSenha.equals("")) {
            cadNome = JOptionPane.showInputDialog(
                    null,
                    "DIGITE SEU NOME",
                    titulo,
                    1);

            cadEmail = JOptionPane.showInputDialog(
                    null,
                    "DIGITE SEU EMAIL",
                    titulo,
                    1);

            cadSenha = JOptionPane.showInputDialog(
                    null,
                    "DIGITE SUA SENHA",
                    titulo,
                    1);

            if (cadEmail.equals("")
                    && cadSenha.equals("")
                    && cadNome.equals("")) {

                titulo = "Sistema Empresarial";
                JOptionPane.showMessageDialog(
                        null,
                        "USUÁRIO NÃO IDENTIFICADO,\nPOR FAVOR, DIGITE NOVAMENTE",
                        "Atenção",
                        2
                );
            }
        }

        // SISTEMA DE LOGIN 
        titulo = "Sistema Login";
        JOptionPane.showMessageDialog(
                null,
                "PÁGINA LOGIN",
                titulo,
                1);

        Usuario user = new Usuario();
        titulo = "Login Usuário";

        user.setNome("");
        user.setEmail("");
        user.setSenha("");

        int tentativas = 0;

        while (user.getEmail().equals("")
                && user.getSenha().equals("")
                && user.getSenha().equals("")) {

            cadEmail = JOptionPane.showInputDialog(
                    null,
                    "DIGITE SEU EMAIL",
                    titulo,
                    1);

            cadSenha = JOptionPane.showInputDialog(
                    null,
                    "DIGITE SUA SENHA",
                    titulo,
                    1);

            user.setNome(cadNome);
            user.setEmail(cadEmail);
            user.setSenha(cadSenha);

            boolean verificado = true;
            for (int i = 0; tentativas < 3; i++) {
                if (user.getNome().equals("")
                        || user.getSenha().equals("")
                        || user.getEmail().equals("")) {

                    tentativas++;
                    titulo = "Sistema Empresarial";
                    JOptionPane.showMessageDialog(
                            null,
                            "USUÁRIO NÃO IDENTIFICADO ATENÇÃO VOCÊ TEM" + tentativas + "/3",
                            "Atenção",
                            2
                    );
                    verificado = false;
                    break;
                } else if (user.getNome().equalsIgnoreCase(cadNome)
                        && user.getEmail().equals(cadEmail)
                        && user.getSenha().equals(cadSenha)) {

                    JOptionPane.showMessageDialog(
                            null,
                            "USUÁRIO IDENTIFICADO, "
                            + "SEJA BEM-VINDO AO SISTEMA DE GERENCIAMENTO",
                            titulo,
                            1
                    );
                    verificado = true;
                    break;

                }
            }

            if (tentativas == 3) {
                JOptionPane.showMessageDialog(
                        null,
                        "USUÁRIO NÃO IDENTIFICADO, APLICAÇÃO ENCERRADA !!",
                        "Exit Error",
                        3
                );
                break;
            }

            Visualizar vw = new Visualizar();
            int escolhaFuncao = 0;
            if (verificado) {
                while (escolhaFuncao <= 0) {

                    String menuEscolhaStr = JOptionPane.showInputDialog(
                            null,
                            vw.exibirOpcoes(),
                            "Exit Error",
                            3
                    );

                    escolhaFuncao = Integer.parseInt(menuEscolhaStr);
                    switch (escolhaFuncao) {
                        case 1 ->
                            JOptionPane.showMessageDialog(
                                    null,
                                    "VENDAS E PEDIDOS",
                                    "Exit Error",
                                    3
                            );
                        case 2 ->
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Estoque",
                                    "Exit Error",
                                    3
                            );

                        default ->
                            throw new AssertionError();

                    }
                }

            }
        }
    }
}
