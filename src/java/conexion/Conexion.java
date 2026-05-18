package conexion;
import java.sql.Connection;
import java.sql.DriverManager;
public class Conexion {
    Connection con;
    public Connection conectar(){
        try{
            Class.forName(
            "com.mysql.cj.jdbc.Driver"
            );
            con =
            DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/registro_usuarios",
            "root",
            ""
            );
            System.out.println(
            "CONEXION EXITOSA"
            );
        }
        catch(Exception e){
            System.out.println(
            "ERROR CONEXION: "
            + e.getMessage()
            );
            throw new RuntimeException(
            "Fallo la conexion: "
            + e.getMessage()
            );
        }
        return con;
    }
}