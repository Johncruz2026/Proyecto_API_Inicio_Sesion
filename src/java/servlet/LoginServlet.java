package servlet;
import dao.UsuarioDAO;
import modelo.Usuario;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet(
urlPatterns={"/login"}
)
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(
    HttpServletRequest request,
    HttpServletResponse response
    )
    throws ServletException,
    IOException{
        doPost(
        request,
        response
        );
    }
    @Override
    protected void doPost(
    HttpServletRequest request,
    HttpServletResponse response
    )
    throws ServletException,
    IOException{
        String correo =
        request.getParameter("correo");
        String contrasena =
        request.getParameter("contrasena");
        Usuario u = new Usuario();
        u.setCorreo(correo);
        u.setContrasena(contrasena);
        UsuarioDAO dao = new UsuarioDAO();
        boolean acceso = dao.login(u);
        if(acceso){
            response.sendRedirect(
            request.getContextPath()
            + "/index.html?estado=ok"
            );
        } else {
            response.sendRedirect(
            request.getContextPath()
            + "/index.html?estado=error"
            );
        }
    }
}