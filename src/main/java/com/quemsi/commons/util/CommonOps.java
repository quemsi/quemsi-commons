package com.quemsi.commons.util;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Supplier;

public class CommonOps {
	private static final int ROUND_PRECISION = 2;
	
	private CommonOps() {}
	
	public static double round(double value) {
		return round(value, ROUND_PRECISION);
	}
	public static double round(double value, int places) {
	    if (places < 0) throw new IllegalArgumentException();

	    long factor = (long) Math.pow(10, places);
	    value = value * factor;
	    long tmp = Math.round(value);
	    return (double) tmp / factor;
	}
	public static <T> T orDefault(T o, T d){
		if(o == null) {
			return d;
		}
		return o;
	}
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@SafeVarargs
	public static <T extends Comparable> T minOf(T... ops){
		T min = null;
		for(T o : ops) {
			if(o != null) {
				if(min == null) {
					min = o;
				} else {
					if(o.compareTo(min) < 0) {
						min = o;
					}
				}
			}
		}
		return min;
	}
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@SafeVarargs
	public static <T extends Comparable> T maxOf(T... ops){
		T max = null;
		for(T o : ops) {
			if(o != null) {
				if(max == null) {
					max = o;
				} else {
					if(o.compareTo(max) > 0) {
						max = o;
					}
				}
			}
		}
		return max;
	}
	public static BigDecimal orZero(BigDecimal num) {
		return num!=null?num:BigDecimal.ZERO;
	}
	public static int compareToZero(BigDecimal num) {
		return orDefault(num, BigDecimal.ZERO).compareTo(BigDecimal.ZERO);
	}
	public static boolean equals(BigDecimal n1, BigDecimal n2) {
		if(n1 == n2) {
			return true;
		}
		return n1 != null && n2 != null && n1.compareTo(n2) == 0;
	}
	public static boolean equalsWithDefZero(BigDecimal n1, BigDecimal n2) {
		return orZero(n1).compareTo(orZero(n2)) == 0;
	}
	public static int compareToWithDefZero(BigDecimal n1, BigDecimal n2) {
		return orZero(n1).compareTo(orZero(n2));
	}
	public static int compateToWithDefEmpty(String n1, String n2) {
		String o1 = orDefault(n1, "");
		String o2 = orDefault(n2, "");
		return o1.compareTo(o2);
	}
	public static Comparator<String> comparatorWithDefEmpty(String n1, String n2) {
		return (o1, o2) -> compateToWithDefEmpty(o1, o2);
	}
	public static String stringOf(Object obj){
		if(obj == null){
			return null;
		}
		if(obj instanceof String str){
			return str;
		}
		return obj.toString();
	}
	public static boolean valueOf(Boolean first, Boolean second, boolean fallback){
		if(first != null){
			return first.booleanValue();
		}
		if(second != null){
			return second.booleanValue();
		}
		return fallback;
	}

	public static boolean isTrue(String str){
		if(str != null){
			String invariant = str.toUpperCase();
			if("YES".equals(invariant) || "TRUE".equals(invariant) 
				|| "Y".equals(invariant) || "T".equals(invariant)
				|| "1".equals(invariant)
				){
				return true;
			}
		}
		return false;
	}

  	public static <T> LinkedList<T> reverse(LinkedList<T> list) {
		if(list == null){
			return null;
		}
		LinkedList<T> reversed = new LinkedList<>();
		for(T t: list){
			reversed.addFirst(t);
		}
		return reversed;
  	}

	public static <K, V> BiFunction<K, V, V> mapValueSupplier(Supplier<V> supplier){
		return (k, v) -> {
			if(v == null){
				v = supplier.get();
			}
			return v;
		};
	}
	public static <K, V> V getOrInit(Map<K, V> map, K key, Supplier<V> supplier){
		return map.compute(key, mapValueSupplier(supplier));
	}
	public static <K, V> V getOrDefault(Map<K, V> map, K key, Supplier<V> supplier){
		if(map.containsKey(key)){
			return map.get(key);
		}
		return supplier.get();
	}

	public static String sanitizePath(String path){
		if(path == null){
			return null;
		}
		if(path.startsWith("~")){
			String home = System.getProperty("user.home");
			if(!StringUtils.isEmptyOrNull(home)	){
				path = path.replaceFirst("^~", home);
			}
		}
		return path;
	}
}