
package com.driver;

public class Main {

    // Class A
    static class A {

        public String meth() {
            return "Invoking method from class A";
        }
    }

    // Class B extends class A
    static class B extends A {

        // Overriding meth() method
        @Override
        public String meth() {
            return "Method is overridden in Extended class B";
        }
    }

    public static void main(String[] args) {

        // Creating object of class B
        B obj = new B();

        // Calling method of class A through B object
        System.out.println(obj.meth());
    }
}
