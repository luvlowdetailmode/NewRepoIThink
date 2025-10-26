package com.example.demo2;

import java.util.ArrayList;
import java.util.List;

public class sanPhamServices {
    private List<sanPham> listsp = new ArrayList<>();

    public boolean them(sanPham sp){
        if(sp.getMa() == null || sp.getSoLuong() < 1 || sp.getSoLuong() > 100){
            throw new IllegalArgumentException("Qua gioi han");
        }
        listsp.add(sp);
        return true;
    }
}
