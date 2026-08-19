package br.com.fiap.apostila13.view;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Exemplo01 {
    static void main(String[] args) {
        //Conectar no banco de dados
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            Connection conexao =  DriverManager.getConnection("jdbc:oracle:thin:@oracle.fiap.com.br:1521:orcl", "rm573058", "091106");
            System.out.println("Sucessfully Connect");

            //inserir um carro no BD
            Statement stm = conexao.createStatement();
            //executar o comando SQL no banco de Dados
            stm.executeUpdate("insert into tb_carro" +
                    "(id , ano , cor , mocelo , valor , automtico)" +
                    "VALUES(4 ,2024 , 'Cinza', 'BYD' , 60000.0 , 1)");
            //fechar conexao
            conexao.close();

        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Not Found" + e.getMessage());
        }catch (SQLException e) {
            System.out.println("Cant possible Connect to DataBase ");
        }


    }
}
