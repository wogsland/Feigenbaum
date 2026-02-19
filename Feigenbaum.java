import util;
import java.lang.Math;

class Feigenbaum {

    public static void main(String args[]){
	Feigenbaum myclass = new Feigenbaum();
	double lambda = 3;
	System.out.println("(l)inear or (t)rigonometric calculation?");
	
	System.out.println("Enter a lambda value (0 to quit):");
	lambda = util.readDouble().doubleValue();
	while(lambda != 0){
		myclass.go(lambda);
		System.out.println("Enter a lambda value (0 to quit):");
		lambda = util.readDouble().doubleValue();
	}//while
    }//main

    /**
     * go - calculates solution sets for the equation
     *            
     *        x(n+1) = lambda*x(n)*(1-x(n))
     */
    public void go(double lambda){ 

	double seed = .5;
	System.out.println("Begining calculation.");
	for( int i=0 ; i<=10000 ; i++){
	    seed = lambda*seed*(1-seed);
	}//forloop

	double arrseed[] = new double[512];
	boolean duplicate = false;
	int index = 0;
	System.out.println("The repeating sequence is:");
	do{
	    seed = lambda*seed*(1-seed);
	    index++;
	    arrseed[index] = truncate(seed);	
	    for(int i=0 ; i<index ;i++){
		if(truncate(seed) == arrseed[i])
		    duplicate = true;
	    }
	    if(!duplicate)
		System.out.println(truncate(seed));
		
	}while(!duplicate);//dowhile loop

    }//go

    /**
     * truncate - cuts a double down to 8 decimal places
     *
     * @param trunk double to be truncated 
     * @return truncated double
     */
    public double truncate(double trunk){
	trunk = trunk * 100000000;
	int temp = (int)trunk;
	trunk = (double)temp;
	trunk = trunk / 100000000;
	return trunk;
    }//truncate

    /**
     * gotrig - calculates solution sets for the equation
     *            
     *        x(n+1) = A*sin(PI*x(n))
     */
    public void gotrig(double A){ 

	double seed = .5;
	System.out.println("Begining calculation.");
	for( int i=0 ; i<=10000 ; i++){
	    seed = A*sin(PI*seed);
	}//forloop

	double arrseed[] = new double[512];
	boolean duplicate = false;
	int index = 0;
	System.out.println("The repeating sequence is:");
	do{
	    seed = A*sin(PI*seed);
	    index++;
	    arrseed[index] = truncate(seed);	
	    for(int i=0 ; i<index ;i++){
		if(truncate(seed) == arrseed[i])
		    duplicate = true;
	    }
	    if(!duplicate)
		System.out.println(truncate(seed));
		
	}while(!duplicate);//dowhile loop

    }//gotrig

}//class
