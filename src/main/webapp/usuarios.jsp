<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.ipsaynan.modelo.Usuario" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>IPS AYNAN - Lista de usuarios</title>
    <style>
        body { font-family: Arial, sans-serif; background: #F8F9FA; padding: 40px; }
        .container { max-width: 700px; margin: auto; background: #fff; padding: 30px; border-radius: 12px; box-shadow: 0 4px 16px rgba(0,0,0,.1); }
        h1 { color: #1E3A5F; font-size: 22px; margin-bottom: 20px; }
        table { width: 100%; border-collapse: collapse; }
        th { background: #1E3A5F; color: #fff; text-align: left; padding: 10px; }
        td { padding: 10px; border-bottom: 1px solid #E9ECEF; }
        .error { background: #FDE8E8; color: #B91C1C; padding: 10px; border-radius: 8px; margin-bottom: 16px; }
        form.filtro { display: flex; gap: 8px; margin-bottom: 20px; }
        form.filtro input { flex: 1; padding: 10px; border: 1.5px solid #DEE2E6; border-radius: 8px; }
        form.filtro button { padding: 10px 20px; background: #1E3A5F; color: #fff; border: none; border-radius: 8px; cursor: pointer; }
        a { display: inline-block; margin-top: 20px; color: #1E3A5F; }
    </style>
</head>
<body>
<div class="container">
    <h1>Lista de usuarios</h1>

    <%
        String error = (String) request.getAttribute("error");
        if (error != null) {
    %>
        <div class="error"><%= error %></div>
    <%
        }
    %>

    <!-- Formulario que usa GET para filtrar -->
    <form class="filtro" action="usuarios" method="get">
        <input type="text" name="correo" placeholder="Filtrar por correo..."
               value="<%= request.getAttribute("filtro") != null ? request.getAttribute("filtro") : "" %>">
        <button type="submit">Buscar</button>
    </form>

    <table>
        <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Correo</th>
        </tr>
        <%
            List<Usuario> usuarios = (List<Usuario>) request.getAttribute("usuarios");
            if (usuarios != null && !usuarios.isEmpty()) {
                for (Usuario u : usuarios) {
        %>
        <tr>
            <td><%= u.getIdUsuario() %></td>
            <td><%= u.getNombre() %></td>
            <td><%= u.getCorreo() %></td>
        </tr>
        <%
                }
            } else {
        %>
        <tr><td colspan="3">No hay usuarios para mostrar.</td></tr>
        <%
            }
        %>
    </table>

    <a href="index.html">← Registrar otro usuario</a>
</div>
</body>
</html>