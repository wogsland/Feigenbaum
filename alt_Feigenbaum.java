import util;
import java.lang.Math;

class Feigenbaum {

    public static void main(String args[]){
	Feigenbaum myclass = new Feigenbaum();
	double lambda = 3;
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
	int terms = 0;
	System.out.println("Begining calculation.");
	for( int i=0 ; i<=10000000 ; i++){
	    seed = lambda*seed*(1-seed);
	}//forloop

	int arraylength = 512;
	double arrseed[] = new double[arraylength];
	boolean duplicate = false;
	int index = 1;
	boolean failure = false;
	System.out.println("The repeating sequence is:");
	do{
	    seed = lambda*seed*(1-seed);
	    arrseed[index] = truncate(seed);	
	    for(int i=0 ; i<index ;i++){
		if(truncate(seed) == arrseed[i])
		    duplicate = true;
	    }
	    if(!duplicate){
		System.out.println(truncate(seed));
		terms++;
	    }//if block
	    index++;
	    if(index == arraylength){
		failure = true;
	    }//if block
	}while(!duplicate & !failure );//dowhile loop
	if(!failure){
	    System.out.print("and it has ");
	    System.out.print(terms);
	    System.out.print(" terms.");
	    System.out.println("");
	}else{
	    System.out.println("trial failed");
	}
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

}//class
