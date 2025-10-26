import java.util.*;

public class AutoBoxingExample {
  
	public static void main(String[] args) {
		List<Integer> amap = List.of(1,2,3,4,5);
		for (int n : amap) {
			int theDouble = autoBoxedDoubleup(n);
			System.out.println(theDouble);
		}
	}

	public static Integer autoBoxedDoubleup(Integer num) {
		return num * num;
	}
}
