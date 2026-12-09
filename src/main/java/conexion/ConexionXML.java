package conexion;

import org.basex.api.client.ClientSession;
import java.io.IOException;

/** Centraliza la conexión al servidor BaseX. */
public final class ConexionXML {
    private static final String HOST = "localhost";
    private static final int PUERTO = 1984;
    private static final String USUARIO = "tienda_app_2";

    private ConexionXML() {}

    public static ClientSession abrir() throws IOException {
        // TODO 1: recuperar BASEX_PASSWORD mediante System.getenv.
        // Comprobar si es null o está vacía; lanzar IllegalStateException.
        // Crear y devolver una ClientSession con host, puerto, usuario y contraseña.
        // No escribir la contraseña en el código ni mostrarla por consola.
        throw new UnsupportedOperationException("TODO 1: abrir conexión");
    }
}
