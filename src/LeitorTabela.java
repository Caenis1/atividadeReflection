public class LeitorTabela {

     public static void lerTabela(Class<?> classe) {
        
        if (classe.isAnnotationPresent(tabela.class)) {

           
            tabela tabela = classe.getAnnotation(tabela.class);

            
            System.out.println("Nome da tabela: " + tabela.value());

        } else {
            System.out.println("A classe " + classe.getSimpleName() + " não possui a anotação @Tabela.");
        }
    }

}
