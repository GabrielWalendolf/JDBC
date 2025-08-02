// Isso faz algo que eu ainda não sei
package org.edu.univille.poo;

// Importante que seja sql no import
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class App
{
    public static void main( String[] args ){
        String url = "jdbc:postgresql://localhost:5432/Atividade_1_POO_II";
        String user = "postgres";
        String password = "postgres12";

        try {
            Connection con = DriverManager.getConnection(url,user,password);
            System.out.println("Conectou!");
            Statement st = (Statement) con.createStatement();
            String sql = "insert into pessoa(nome,cpf) values('Senna','123456789');";
            st.execute(sql);
        } catch (SQLException e){
            System.out.println("Deu erro!");
            e.printStackTrace();
        }
    }
}
