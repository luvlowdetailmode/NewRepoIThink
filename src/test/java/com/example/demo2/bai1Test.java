package com.example.demo2;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class bai1Test {
    bai1 codeTest = new bai1();
    @Test
    public void case1(){
        assertEquals(9,codeTest.TinhSoLe(5));
    }
    @Test
    public void case2(){
        assertEquals(25,codeTest.TinhSoLe(10));
    }
    @Test
    public void case3(){
        assertEquals(2500,codeTest.TinhSoLe(100));
    }
    @Test
    public void case4(){
        assertEquals(4,codeTest.TinhSoLe(3));
    }
    @Test
    public void case5(){
        assertThrows(IllegalArgumentException.class,() -> codeTest.TinhSoLe(10000));
    }
}