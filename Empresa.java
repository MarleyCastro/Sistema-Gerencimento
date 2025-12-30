
package sistemagerenciamento;

public class Empresa {
    private int codigo;
    private String nome;
    private String endereco;
    private String cidade;
    private int uf;
    private String telefone;
    private String cnpj;
    private String contato;
    private String email;
    private String msgBoleto;
    private int quantVias;

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public int getUf() {
        return uf;
    }

    public void setUf(int uf) {
        this.uf = uf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getContato() {
        return contato;
    }

    public void setContato(String contato) {
        this.contato = contato;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMsgBoleto() {
        return msgBoleto;
    }

    public void setMsgBoleto(String msgBoleto) {
        this.msgBoleto = msgBoleto;
    }

    public int getQuantVias() {
        return quantVias;
    }

    public void setQuantVias(int quantVias) {
        this.quantVias = quantVias;
    }
}

