package com.ipsaynan.dao;

import com.ipsaynan.conexion.ConexionDB;
import com.ipsaynan.modelo.Usuario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    // Listar todos los usuarios (o filtrar por correo si se pasa el parámetro)
    public List<Usuario> listarUsuarios(String filtroCorreo) throws SQLException {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT id_usuario, nombre, correo FROM usuario";
        if (filtroCorreo != null && !filtroCorreo.isEmpty()) {
            sql += " WHERE correo LIKE ?";
        }
        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            if (filtroCorreo != null && !filtroCorreo.isEmpty()) {
                stmt.setString(1, "%" + filtroCorreo + "%");
            }
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Usuario(
                            rs.getInt("id_usuario"),
                            rs.getString("nombre"),
                            rs.getString("correo")));
                }
            }
        }
        return lista;
    }

    // Insertar usuario; devuelve true si se insertó
    public boolean insertarUsuario(Usuario usuario) throws SQLException {
        String sql = "INSERT INTO usuario (nombre, correo) VALUES (?, ?)";
        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, usuario.getNombre());
            stmt.setString(2, usuario.getCorreo());
            return stmt.executeUpdate() > 0;
        }
    }

    // Verificar si un correo ya existe
    public boolean existeCorreo(String correo) throws SQLException {
        String sql = "SELECT COUNT(*) FROM usuario WHERE correo = ?";
        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, correo);
            try (ResultSet rs = stmt.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0;
            }
        }
    }
}