
package caminhada.Mercado;


public class Venda {
    
    public void processarItem(Produto item,int quantidade){
        if (quantidade>0){
            if (quantidade <= item.getEstoque()){
                double valorfinal = quantidade * item.getPreco() ;
                System.out.println("Valor do Produto "+ item.getNome()+": "+ valorfinal);
            }else{
                System.out.println("Produto fora de estoque");
            }
        
       
        }else{
            System.out.println("Valor não correspondete!");
        }
    }
}