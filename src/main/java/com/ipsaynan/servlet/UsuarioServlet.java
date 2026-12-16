package com.ipsaynan.servlet;

import com.ipsaynan.dao.UsuarioDAO;
import com.ipsaynan.modelo.Usuario;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/usuarios")
public class UsuarioServlet extends HttpServlet {

    private final UsuarioDAO dao = new UsuarioDAO();

    // GET: lista usuarios (acepta ?correo=... para filtrar)
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String filtroCorreo = request.getParameter("correo"); // parámetro GET
        try {
            List<Usuario> usuarios = dao.listarUsuarios(filtroCorreo);
            request.setAttribute("usuarios", usuarios);
            request.setAttribute("filtro", filtroCorreo == null ? "" : filtroCorreo);
            request.getRequestDispatcher("/usuarios.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("error", "Error al listar: " + e.getMessage());
            request.getRequestDispatcher("/usuarios.jsp").forward(request, response);
        }
    }

    // POST: recibe datos del formulario HTML e inserta
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String nombre = request.getParameter("nombre");   // parámetro POST
        String correo = request.getParameter("correo");   // parámetro POST
        String error = null;

        if (nombre == null || nombre.trim().isEmpty() || correo == null || correo.trim().isEmpty()) {
            error = "Nombre y correo son obligatorios.";
        } else if (!correo.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            error = "El correo no tiene un formato válido.";
        } else {
            try {
                if (dao.existeCorreo(correo.trim())) {
                    error = "El correo ya está registrado.";
                } else {
                    dao.insertarUsuario(new Usuario(0, nombre.trim(), correo.trim()));
                }
            } catch (Exception e) {
                error = "Error al insertar: " + e.getMessage();
            }
        }

        if (error != null) {
            request.setAttribute("error", error);
            request.setAttribute("nombrePrevio", nombre);
            request.setAttribute("correoPrevio", correo);
            doGet(request, response);
        } else {
            // Patrón Post-Redirect-Get para evitar reenvío
            response.sendRedirect(request.getContextPath() + "/usuarios");
        }
    }
}