package ni.edu.uam.UAM_APP.run;

import org.openxava.util.*;

/**
 * Ejecuta esta clase para arrancar la aplicación.
 *
 * Con OpenXava Studio/Eclipse: Botón derecho del ratón > Run As > Java Application
 */

public class UAM_APP {

	public static void main(String[] args) throws Exception {
		DBServer.start("UAM_APP-db"); // Para usar tu propia base de datos comenta esta línea y configura src/main/webapp/META-INF/context.xml
		AppServer.run("UAM_APP"); // Usa AppServer.run("") para funcionar en el contexto raíz
	}

}
