package StreamApi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamExample2 {
	public static void main(String[] args) {
		
		//1st question
		List<Integer> l1 = Arrays.asList(1, 2, 3, 4, 5);
		l1.stream().filter(x -> x%2==0).forEach(x -> System.out.println(x));
		
		//2nd question
		List<String> s1 = Arrays.asList("Nithin", "Rathod");
		s1.stream().map(x -> x.toUpperCase()).forEach(System.out::println);
		
		//3rd question
		List<String> s2 = Arrays.asList("This is first word not second word", "This is Second word not first but second");
		Map<String, Long> m1 = s2.stream().flatMap(s -> Arrays.stream(s.split(" "))).collect(Collectors.groupingBy( word -> word, Collectors.counting()));
		System.out.println(m1);
		
	}
}
