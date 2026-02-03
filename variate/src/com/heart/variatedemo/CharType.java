package com.heart.variatedemo;

public class CharType {
    public static void main(String[] args) {
        //char 占2个字节
        char c = 'a';
        int i = c;

        System.out.println(c);  //a
        System.out.println(i);  //97 -->对应ASCII码表

    }
}
