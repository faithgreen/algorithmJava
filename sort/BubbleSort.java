import java.util.Random;

public class BubbleSort{

    public static void main(String[] args){

        BubbleSort bs = new BubbleSort();
        bs.sort();
    }

    private void sort(){
        // 1. init a Random array with bound [1,20].
        Integer[] arrInt = generateArr(20, 20);
        int length = arrInt.length;

        System.out.println("array before sorted:");
        for(int i = 0; i < length; i++){
            System.out.print(arrInt[i]+" ");
        }

           // 2. do the bubble sorting.
        for(int i = length-1; i>=0; i--){
            boolean flag = true;
            for(int j = 0; j < i; j++){
                if(arrInt[j]>arrInt[j+1]){
                    swap(arrInt, j, j+1);
                    flag = false;
                }
            }
            if(flag){
                break;
            } 
        }
            
        System.out.println("array after sorted:");
        for(int i = 0; i < length; i++){
                System.out.print(arrInt[i] + " ");
        }
    }

    private Integer[] generateArr(int upperBound, int size){
        Random ra = new Random();
        Integer[] arr = new Integer[size];
        for(int i = 0; i < size; i++){
            arr[i] = ra.nextInt(upperBound + 1) + 1;
        }
        return arr;
    }

    private void swap(Integer[] arrInt, int prevIndex, int index){
            int temp = arrInt[prevIndex];
            arrInt[prevIndex] = arrInt[index];
            arrInt[index] = temp;
    }
}
