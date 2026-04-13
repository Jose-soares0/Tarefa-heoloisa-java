
package caminhada.Mercado;


public class ProdutoImportado extends Produto {
    private String dataImportacao;
    protected float taxaImportacao;

    public ProdutoImportado(String dataImportacao, String nome, Double preco, int estoque,float taxaImportacao) {
        super(nome, preco, estoque);
        this.dataImportacao = dataImportacao;
        this.taxaImportacao = taxaImportacao;
    }

    public float getTaxaImportacao() {
        return taxaImportacao;
    }

    public void setTaxaImportacao(float taxaImportacao) {
        this.taxaImportacao = taxaImportacao;
    }
    
    

    public String getDataImportacao() {
        return dataImportacao;
    }

    public void setDataImportacao(String dataImportacao) {
        this.dataImportacao = dataImportacao;
    }
    
    @Override
    public void vender(int valor){
        if (valor>0){
            if (valor <= getEstoque()){
                this.estoque= valor;
                System.out.println("Vendido "+ (valor + this.taxaImportacao)+" da "+getNome()+"(Importado)");
            }else{
                System.out.println("Fora de estoque");
            }
            
        }else{
            System.out.println("Valor não correspondente!");
        }
        
        
        
    }
}
