package com.thurein.oop;

public class Main{

	public static void main(String[] args) {

        Person p = new Employee("Thurein", 22, "EMP001", 1500);
        p.introduce();
        Workable w = new Employee("Thurein", 22, "EMP0001", 1500);
        w.work();
	}
}
