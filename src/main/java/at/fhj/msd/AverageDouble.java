package at.fhj.msd;

public class AverageDouble {

    public static double findAverageDouble(double[] num){
        double result=0.0;
        int count=0;

        for (double n:num){
            result +=n;
            count++;
        }

        return result/count;
    }
}