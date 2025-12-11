public class JLocacao extends javax.swing.JFrame {
    double[] locacao = new double[10];
    double qtdCorsa = 0;
    double qtdCelta = 0;
    double qtdFiesta = 0;
   
    public void addCompras(double valor){
        for(int i = 0; i < locacao.length; i++){
            if(locacao[i] == 0){
                locacao[i] = valor;
                break;
            }
        }
    }
   
    public double getTotal(){
        double total = 0;
        for(int i = 0; i < locacao.length; i++){
            if(locacao[i] > 0){
                total += locacao[i];
            }
        }
        return total;
    }
   
    public void limparCampos(){
        txtDias.setText("");
        txtDias.requestFocus();
    }



 private void btnFinalizarActionPerformed(java.awt.event.ActionEvent evt) {                                             
        lblResultado.setText("Compras Finalizada, Total: "+getTotal());
        limparCampos();    


private void btnMaisActionPerformed(java.awt.event.ActionEvent evt) {                                        
     if(qtdCorsa > qtdCelta && qtdCorsa > qtdFiesta){
         lblResultado.setText("Corsa mais locado - qtd:" +qtdCorsa);
     }else if(qtdCelta > qtdCorsa && qtdCelta > qtdFiesta){
         lblResultado.setText("Celta mais locado - qtd" +qtdCelta);
     }else{
         lblResultado.setText("Fiesta mais locado - qtd" +qtdFiesta);
     }  
    }          



private void btnMenosActionPerformed(java.awt.event.ActionEvent evt) {                                         
        if (qtdCorsa < qtdCelta && qtdCorsa < qtdFiesta){
            lblResultado.setText("Corsa menos locado - qtd" +qtdCorsa);
        }else if(qtdCelta < qtdCorsa && qtdCelta < qtdFiesta){
            lblResultado.setText("Celta menos locado - qtd" +qtdCelta);
        }else{
            lblResultado.setText("Fiesta menos locado - qtd" +qtdFiesta);
    }
    }        



private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {                                       
        int veiculo = cbxVeiculo.getSelectedIndex();
        int dias = Integer.parseInt(txtDias.getText());
        double total = 0;
       
        switch(veiculo){
            case 0:
                //corsa prata
                total = dias * 80.50;  
                qtdCorsa++;
                break;
            case 1:
                //celta preto
                total = dias * 78.90;
                qtdCelta++;
                break;
            case 2:
                //fiesta vermelho
                total = dias * 85.00;
                qtdFiesta++;
                break;
        }
        addCompras(total);
        lblResultado.setText("Produto adicionado");
    }                              