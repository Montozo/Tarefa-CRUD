import java.sql.*;

public class Main {
    static Connection conexao;

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/usuarios?useSSL=false&serverTimeZone=UTC";
        String user = "kaiky";
        String senha = ";)";

        try {
            conexao = DriverManager.getConnection(url, user, senha);
            System.out.println("Conectado");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        //addUsuario(1 , "jao" , "jao@gmail.com");
        //addUsuario(2 , "Zezao" , "ze@gmail.com");

        //removerUsuario("Zezao");
        //updateEmailUsuario("jao" , "jaozao@gmail.com");
        listaUsuarios();

    }

    private static void addUsuario(int id , String nome , String email){
        String statement = "INSERT INTO usuarios(id , nome , email) VALUES (? , ? , ?)";
        try {
            PreparedStatement ps = conexao.prepareStatement(statement);
            ps.setInt(1 , id);
            ps.setString(2 , nome);
            ps.setString(3 , email);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    private static void removerUsuario(String nome){
        try {
            PreparedStatement ps = conexao.prepareStatement("DELETE FROM usuarios WHERE nome = ?");
            ps.setString(1, nome);

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static void updateEmailUsuario(String nome , String novoEmail){
        try {
            PreparedStatement ps = conexao.prepareStatement("UPDATE usuarios SET email = ? WHERE nome = ?");
            ps.setString(1 , novoEmail);
            ps.setString(2 , nome);

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    private static void listaUsuarios(){
        try {
            PreparedStatement ps = conexao.prepareStatement("SELECT * FROM usuarios");
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String email = rs.getString("email");

                System.out.printf("Id: %d nome: %s email: %s \n", id , nome ,email);
            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}


