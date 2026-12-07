package kata5;

public class Main {

	static void main(String[] args) throws Exception {
		if (args.length != 5) {
			System.err.println("Uso: <id> <host> <puerto> <url-consul> <nombre-servicio>");
			return;
		}
		Webservice webservice = new Webservice(args[0], args[1], Integer.parseInt(args[2]), args[3], args[4]);
		webservice.start();
	}
}
