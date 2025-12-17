public class Method {

    public static void evenPossitive(int[] array){

        for(int i =0;i<array.length;i++){
            if(array[i]>0 && array[i] % 2 ==0){
                System.out.println("The evenPositive number is "+array[i]+"");
            }
        }
         
    }

    public static void main(String[] args) {
        int[] Arr ={-2,0,4,2,9,1,-8,7};
        evenPossitive( Arr);
    }
    
}
