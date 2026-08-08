package com.example.lab4;

import java.util.ArrayList;
import java.util.List;

public class CheckListNote extends Note {

    // เปลี่ยนจาก String ธรรมดา เป็น List เพื่อให้เก็บได้หลายๆ ข้อ
    private List<String> items;

    // สร้าง Constructor เพื่อเตรียมพร้อมให้ ArrayList ใช้งานได้
    public CheckListNote() {
        this.items = new ArrayList<>();
    }

    // เพิ่มรายการใหม่เข้าไปในลิสต์
    public void addItem(String item) {
        this.items.add(item);
    }

    // Getter สำหรับดึงรายการทั้งหมด
    public List<String> getItems() {
        return items;
    }

    @Override
    public void getSummary() {
        System.out.println("Title : " + getTitle() + " Date : " + getCreatedDate());
        System.out.println("Items : " + items); // จะปริ้นท์ออกมาเป็น [ข้อ1, ข้อ2, ข้อ3]
    }
}