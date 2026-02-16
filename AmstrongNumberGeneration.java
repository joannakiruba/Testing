public class AmstrongNumberGeneration {
    public static void main(String[] args) {
        int input = 1000000000;
        int base=1,nod=1,place=10,baseSum=0,sum;
        int[] ones = {0,1,2,3,4,5,6,7,8,9};

        long start=System.nanoTime();

        for(;base<=input;base++){
            if(base==place){
                place *= 10;
                nod++;
                for(int i=0;i<10;i++) ones[i] *= i;
            }
            if(base%10==0){
                baseSum=0;
                int num=base/10;
                for(int i=1;i<nod;i++){
                    baseSum+=ones[num%10];
                    num/=10;
                } sum = baseSum;
            }
            else sum = baseSum + ones[base%10];
            if(base==sum) System.out.print(base + " ");
        }

        long end=System.nanoTime();
        
        System.out.print("time complexity: " + (end-start)/1000000000.0);
    }
}