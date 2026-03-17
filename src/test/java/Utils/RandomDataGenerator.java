package Utils;

import java.util.Random;

public class RandomDataGenerator {
	public static String generateEmail()
	{

	Random random=new Random();

	return "qa"+random.nextInt(10000)+"@gmail.com";

	}

	}

