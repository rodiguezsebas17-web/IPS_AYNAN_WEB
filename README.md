# IPS AYNAN - Módulo Web de Usuarios

Proyecto web con formulario HTML, Servlet (métodos GET y POST) y vista JSP,
conectado a MySQL (XAMPP). Implementa el módulo de usuarios del sistema
IPS AYNAN.

## Tecnologías utilizadas

- Java 17+ (JDK)
- Maven 3.8+
- Apache Tomcat 9 (NO usar Tomcat 10/11: el proyecto usa `javax.servlet`)
- MySQL (XAMPP)
- HTML5, Servlets, JSP

## Estructura del proyecto

    IPS_AYNAN_WEB/
    ├── pom.xml
    ├── src/
    │   └── main/
    │       ├── java/
    │       │   └── com/ipsaynan/
    │       │       ├── conexion/ConexionDB.java
    │       │       ├── modelo/Usuario.java
    │       │       ├── dao/UsuarioDAO.java
    │       │       └── servlet/UsuarioServlet.java
    │       └── webapp/
    │           ├── index.html        (formulario HTML)
    │           └── usuarios.jsp      (vista JSP)
    └── README.md

## Base de datos

1. Iniciar MySQL en XAMPP.
2. En phpMyAdmin, crear la base `ips_aynan` y ejecutar:

    CREATE DATABASE IF NOT EXISTS ips_aynan;
    USE ips_aynan;

    CREATE TABLE IF NOT EXISTS usuario (
        id_usuario INT AUTO_INCREMENT PRIMARY KEY,
        nombre VARCHAR(100) NOT NULL,
        correo VARCHAR(100) NOT NULL UNIQUE
    );

## Compilar el proyecto

Desde la raíz del proyecto:

    mvn clean package

Se genera el archivo `target/IPS_AYNAN_WEB.war`.

## Desplegar en Tomcat 9

1. Copiar `IPS_AYNAN_WEB.war` a la carpeta `webapps/` de Tomcat 9.
2. Copiar `mysql-connector-j-8.3.0.jar` a la carpeta `lib/` de Tomcat 9.
3. Iniciar Tomcat con `bin/startup.bat` (Windows) o `bin/startup.sh` (Linux/Mac).

## Cómo reproducir el flujo

1. Abrir en el navegador: `http://localhost:8080/IPS_AYNAN_WEB/`
2. **Registrar usuario (POST):** completar nombre y correo en el formulario HTML
   y pulsar "Guardar". El formulario envía los datos por POST al Servlet.
3. El Servlet (`UsuarioServlet.doPost`) valida los datos e inserta el registro
   en MySQL. Luego redirige a `/usuarios` (JSP) donde se muestra la lista.
4. **Listar usuarios (GET):** en la página `/usuarios` se muestra la tabla con
   los usuarios registrados.
5. **Filtrar por correo (GET):** escribir un correo en el campo "Filtrar por
   correo" y pulsar "Buscar". La petición viaja por GET con el parámetro
   `correo` y el Servlet `doGet` devuelve la lista filtrada.

## Validaciones implementadas

- Nombre y correo obligatorios.
- Formato válido de correo.
- Longitud máxima de nombre (100) y correo (100).
- Correo duplicado (restricción UNIQUE en la tabla `usuario`).