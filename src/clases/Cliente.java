package clases;

import java.rmi.Naming;

public class Cliente {
    public static String consultar(int id) throws Exception {
        String respuesta = null;
        String rmiOjectName = "rmi://localhost/Datos";        Servidor servicio= (Servidor) Naming.lookup(rmiOjectName);
        return servicio.consultar(id);

    }

    static void main(String[] args) {
        try {
            System.out.println(consultar(30));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}