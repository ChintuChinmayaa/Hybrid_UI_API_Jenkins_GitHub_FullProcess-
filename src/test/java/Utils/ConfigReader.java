package Utils;
import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

	 public static Properties prop;

	public static String getProperty(String key)
	{

	try{

	

	FileInputStream file=
	new FileInputStream("/Hybrid_UI_API_Jenkins_GitHub_FullProcess/src/test/resources/config.properties");
	prop=new Properties();

	prop.load(file);

	}catch(Exception e){

	e.printStackTrace();

	}

	return prop.getProperty(key);

	}

	}


