package com.example.demo2;

public class bai1
{
    public Integer TinhSoLe(int n){
        int tong = 0;
        if(n < 0 || n > 1000){
            throw new IllegalArgumentException("qua gioi han");
        }
        for(int i = 1; i <= n;i++){
            if(i % 2 != 0){
                tong +=i;
            }
        }
        return tong;
    }
}
