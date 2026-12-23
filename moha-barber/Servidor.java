import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;

public class Servidor {

    public static void main(String[] args) throws Exception {

        Path raiz = Path.of(".").toAbsolutePath().normalize();

        HttpServer servidor = HttpServer.create(
                new InetSocketAddress("0.0.0.0", 8000), 0
        );

        servidor.createContext("/", intercambio -> {

            String ruta = intercambio.getRequestURI().getPath();

            if (ruta.equals("/")) {
                ruta = "/index.html";
            }

            Path archivo = raiz.resolve("." + ruta).normalize();

            if (!archivo.startsWith(raiz)
                    || !Files.isRegularFile(archivo)) {
                intercambio.sendResponseHeaders(404, -1);
                intercambio.close();
                return;
            }

            String tipo = Files.probeContentType(archivo);

            if (tipo != null) {
                intercambio.getResponseHeaders()
                        .set("Content-Type", tipo);
            }

            byte[] contenido = Files.readAllBytes(archivo);

            intercambio.sendResponseHeaders(200, contenido.length);
            intercambio.getResponseBody().write(contenido);
            intercambio.close();
        });

        servidor.start();

        System.out.println("Servidor iniciado en puerto 8000");
    }
}