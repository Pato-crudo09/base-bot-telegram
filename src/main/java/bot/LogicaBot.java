package bot;

// ============================================================
//  LogicaBot.java  ->  ESTE ES EL ARCHIVO DEL ALUMNO
//  Aquí va la lógica de tu bot. Por ahora hace lo más simple:
//  recibe un mensaje y responde con ese mismo mensaje.
//  En clase vamos a crecerlo desde aquí.
// ============================================================

public class LogicaBot {

    // Este método recibe lo que el usuario escribió en Telegram
    // y devuelve el texto que el bot le va a contestar.
    public String responder(String mensaje) {
        return "Me escribiste: " + mensaje;
    }
}
