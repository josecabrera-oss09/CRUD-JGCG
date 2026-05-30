package sistema.empleadosDAL;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class conexion {
    private static String User = "root";
    private static String Password = "123456789";
    private static String Url = "jdbc:mysql://localhost:3306/sistema?user=root&password=123456789";
    private static Connection conx = null;
    
    public Connection getConnection(){
        try{
            conx = (Connection) DriverManager.getConnection(Url, User, Password);
            System.out.println(">. Conexion Establecida");
        }catch (SQLException e){
            System.out.println(">. Error en la conexion");
        }
        return conx;
    }
    
    public int ejecutarSentenciaSQL(String strSentenciaSQL) {
        try {
            PreparedStatement pstm = conx.prepareStatement(strSentenciaSQL);
            pstm.execute();
            return 1;
        } catch (SQLException e) {
            System.out.println(">. Error al ejecutar sentencia: " + e);
            return 0;
        }
    }       
        public ResultSet consultarRegistros(String strSentenciaSQL) {
        try {
            PreparedStatement pstm = conx.prepareStatement(strSentenciaSQL);
            ResultSet respuesta = pstm.executeQuery();
            return respuesta;
        } catch (Exception e) {
            System.out.println(">. Error al consultar registros: " + e);
            return null;
        }
    }
}