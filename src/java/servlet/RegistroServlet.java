package servlet;

import dao.UsuarioDAO;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;

import javax.servlet.http.*;

import modelo.Usuario;

@WebServlet(
urlPatterns={"/registro"}
)

public class RegistroServlet
extends HttpServlet {

    protected void doPost(
    HttpServletRequest request,
    HttpServletResponse response
    )

    throws ServletException,
    IOException{

        Usuario u =
        new Usuario();

        u.setNombre(
        request.getParameter(
        "nombre"
        ));

        u.setApellido(
        request.getParameter(
        "apellido"
        ));

        u.setTipoDocumento(
        request.getParameter(
        "tipo_documento"
        ));

        u.setNumeroDocumento(
        request.getParameter(
        "numero_documento"
        ));

        u.setCorreo(
        request.getParameter(
        "correo"
        ));

        u.setContrasena(
        request.getParameter(
        "contrasena"
        ));

        UsuarioDAO dao =
        new UsuarioDAO();

        response.setContentType(
        "application/json"
        );

        if(
        dao.registrar(u)
        ){

            response.getWriter()
            .write(
            "{\"mensaje\":\"Usuario registrado correctamente\"}"
            );

        }

        else{

            response.getWriter()
            .write(
            "{\"mensaje\":\"Error registro\"}"
            );

        }

    }

}
