
package br.com.fiap.conexoes;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBDD {
	public Connection conexao() throws ClassNotFoundException, SQLException {
		// Conecta com o MySQL dentro do Docker
		Class.forName("com.mysql.cj.jdbc.Driver");

		// A aplicação vai ligar-se ao serviço 'db' na porta 3306, na base de dados 'energylabdb'
		return DriverManager.getConnection(
				"jdbc:mysql://db:3306/energylabdb", // host:porta/database
				"user",                            // usuário
				"password"                         // senha
				                          );
	}
}