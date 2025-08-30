package configFile;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Properties;

public class PropertiesFile {
	
	 static Properties prop = new Properties();
	
	
	
	public static void main(String[] args) {
	readPropertyFile();
	writePropertyFile();
	readPropertyFile();
		
	}
	
	
	public static void readPropertyFile() {
		
		
	try {
		InputStream input = new FileInputStream("C:/SeleniumAutomation/DemoMavenProject/src/test/java/configFile/config.properties");
		prop.load(input);
		
		String Value=prop.getProperty("Browser");
		System.out.println(Value);
	} catch (Exception e) {
		
		e.printStackTrace();
	}
				
	
		
	}
	
	
	public static void writePropertyFile() {
		
		
		
		try {
			OutputStream output = new FileOutputStream("C:/SeleniumAutomation/DemoMavenProject/src/test/java/configFile/config.properties");
			prop.setProperty("Browser", "bunny");
			prop.store(output, null);
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	

}
