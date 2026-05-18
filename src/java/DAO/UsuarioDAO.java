package dao;

import conexion.Conexion;
import modelo.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioDAO {

    Conexion cn =
    new Conexion();

    Connection con;

    PreparedStatement ps;

    ResultSet rs;

    // REGISTRO
    public boolean registrar(
    Usuario u
    ){

        String sql =
        "INSERT INTO usuarios("
        + "nombre,"
        + "apellido,"
        + "tipo_documento,"
        + "numero_documento,"
        + "correo,"
        + "contrasena"
        + ") VALUES(?,?,?,?,?,?)";

        try{

            con =
            cn.conectar();

            ps =
            con.prepareStatement(
            sql
            );

            ps.setString(
            1,
            u.getNombre()
            );

            ps.setString(
            2,
            u.getApellido()
            );

            ps.setString(
            3,
            u.getTipoDocumento()
            );

            ps.setString(
            4,
            u.getNumeroDocumento()
            );

            ps.setString(
            5,
            u.getCorreo()
            );

            ps.setString(
            6,
            u.getContrasena()
            );

            ps.executeUpdate();

            return true;

        }

        catch(Exception e){

            System.out.println(
            e.getMessage()
            );

        }

        return false;

    }

    // LOGIN
    public boolean login(
    Usuario u
    ){

        String sql =
        "SELECT * FROM usuarios "
        + "WHERE LOWER(TRIM(correo)) = LOWER(TRIM(?)) "
        + "AND TRIM(contrasena)=TRIM(?)";

        try{

            con =
            cn.conectar();

            ps =
            con.prepareStatement(
            sql
            );

            ps.setString(
            1,
            u.getCorreo()
            );

            ps.setString(
            2,
            u.getContrasena()
            );

            rs =
            ps.executeQuery();

            if(
            rs.next()
            ){

                System.out.println(
                "LOGIN CORRECTO"
                );

                return true;

            }

            System.out.println(
            "LOGIN FALLIDO"
            );

        }

        catch(Exception e){

            System.out.println(
            "ERROR LOGIN: "
            + e.getMessage()
            );

        }

        return false;

    }

}