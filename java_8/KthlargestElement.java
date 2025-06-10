import java.util.Arrays;
import java.util.Collections;
import java.util.Arrays;
import java.util.Collections;

public class KthlargestElement {
        public static void main(String[] args) {
            int[] nums={3,2,1,5,6,4};
            System.out.println(Kth(nums,2));
        }
        static int Kth(int[] nums,int k){
            Integer[] boxedArr = Arrays.stream(nums).boxed().toArray(Integer[]::new);
            Arrays.sort(boxedArr, Collections.reverseOrder());
            for(int j=0;j<nums.length;j++){
                if(j==(k-1)){
                    return boxedArr[j];
                }
            }
            return -1;
        }

    }

