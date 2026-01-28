package com.app.pack;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Helloworld {

	public static void main(String[] args) {
		
List<Integer> list=Arrays.asList(10,12,14,15,16,18,28);
		
		System.out.println(sum(list));
	}
	
	private static int sum(List<Integer> list)
	{
		return list.stream().filter(i->i>5).mapToInt(i->i).sum();
		
	}

}
