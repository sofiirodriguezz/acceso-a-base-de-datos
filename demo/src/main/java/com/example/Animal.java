package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Animal {
    
    // crear una app que tenga acceso a una tabla animales
    // los animales deben tener nombre y tipo
    // OBLIGATORIO: tener id

    // vamos a generar algunas constantes

    private static final String SQL_DROP = "DROP TABLE IF EXISTS ANIMALES";
    private static final String SQL_CREATE = "CREATE TABLE ANIMALES (\"\r\n" + //
                "                + \"ID INT PRIMARY KEY, \" +\r\n" + //
                "                \"NOMBRE VARCHAR(100) NOT NULL, \" \r\n" + //
                "                +\"TIPO VARCHAR(100) NOT NULL)";

    private static final String SQL_INSERT = "INSERT INTO ANIMALES VALUES (1,'Molly','gato'),\" +\r\n" + //
                "            \"(2,'Helga', 'perro'), (3, 'Melba', 'perro'), (4,'Rocky','tortuga')";

    private static final String SQL_SELECT = "SELECT * FROM ANIMALES ";

    private static final String SQL_DELETE = "DELETE FROM ANIMALES WHERE ID= 4";

    private static final Logger logger = LogManager.getLogger(Animal.class);




    public static void main(String[] args) {

        // nos conectamos a la base de datos:
        Connection connection = null;

        try {
            // CONECTARNOS CON LA BASE DE DATOS
            connection = getConnection();
            //  ORDENES A LA BASE DE DATOS
            Statement statement = connection.createStatement();

            statement.execute(SQL_DROP);

            statement.execute(SQL_CREATE);

            statement.execute(SQL_INSERT);
            
            // consulta a la base de datos
            ResultSet rs = statement.executeQuery(SQL_SELECT);
            
            // imprimir por consola
            // rs.next va a ir moviendo el puntero interno, atraves de rs, y me va a indicar si tengo un elem en la posicion siguiente
            while(rs.next()){
                System.out.println("Nombre:" + rs.getString(2) + " - " + "Tipo: " + rs.getString(3));
                logger.info("Nombre: " + rs.getString(2) + " - "+ "Tipo: " + rs.getString(3));
            }

            // ordenarle a la base de datos que borre un valor
           
            statement.execute(SQL_DELETE);
            logger.warn("ADVERTENCIA: Se borro un animal de la tabla con id = 4");

            // guardar en java la nueva consulta
            rs= statement.executeQuery(SQL_SELECT);

            // imprimir la consulta
            while(rs.next()){
                System.out.println("Nombre:" + rs.getString(2) + " - " + "Tipo: " + rs.getString(3));
                logger.info("Nombre:" + rs.getString(2) + " - " + "Tipo: " + rs.getString(3));
            }





        } catch (Exception e) {

            e.printStackTrace();

        }finally{
            // cerrar la conexion a la base de datos
            try {
                connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }



        }
        
    }
    public static Connection getConnection() throws Exception{
        // buscar el driver en la clase h2 
        Class.forName("org.h2.Driver");
        return DriverManager.getConnection("jdbc:h2:~/AccesoBD", "sa","sa");
    }


}
