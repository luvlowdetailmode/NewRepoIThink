package com.example.demo2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class sanPhamServicesTest {
    private sanPhamServices spservices;

    @BeforeEach
    public void setup(){
        spservices = new sanPhamServices();
    }

    @Test
    public void case1(){
        sanPham listsp = new sanPham("TH0123","Skibidi",2006,50000,5,"Hang hoa");

        assertTrue(spservices.them(listsp));
    }
    @Test
    public void case2(){
        sanPham listsp = new sanPham("TH0123","Skibidi",2006,50000,10,"Hang hoa");
        assertTrue(spservices.them(listsp));
    }
    @Test
    public void case3(){
        sanPham listsp = new sanPham("TH0123","Skibidi",2006,50000,30,"Hang hoa");

        assertTrue(spservices.them(listsp));
    }
    @Test
    public void case4(){
        sanPham listsp = new sanPham("TH0123","Skibidi",2006,50000,48,"Hang hoa");

        assertTrue(spservices.them(listsp));
    }
    @Test
    public void case5(){
        sanPham listsp = new sanPham("TH0123","Skibidi",2006,50000,-5,"Hang hoa");

        assertThrows(IllegalArgumentException.class, () -> spservices.them(listsp));
    }
}