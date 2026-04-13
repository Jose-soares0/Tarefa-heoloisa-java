/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package caminhada.Mercado;

public class Mercado {

    public static void main(String[] args) {
        ProdutoImportado base = new ProdutoImportado("10/12/2006","Base",400.00,25,14);
        Perecivel serrote = new Perecivel("12/05/2006","Base",950.00,10);
        Venda primeira = new Venda();
        
        
        base.vender(15);
        serrote.vender(25);
       primeira.processarItem(base, 24);
    }
}