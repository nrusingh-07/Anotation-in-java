package kodnest.java.annotation.costome;

public class Sampling {
	@Validate(message="This method is for validation purpose")
      void validateAge(int age) {
    	  System.out.println("Age is " + age);
      }
}
