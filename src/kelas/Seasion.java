/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kelas;

/**
 *
 * @author Pongo
 */
public class Seasion {
    
    private static String Username,Nama , Email, fullname, status;
    public static String getUsername() {
        return Username;
    }

    public static void setUsername(String username) {
        Seasion.Username = username;
    }

    public static String getEmail() {
        return Email;
    }

    public static void setEmail(String email) {
        Seasion.Email = email;
    }

    public static String getFullname() {
        return fullname;
    }

    public static void setFullname(String fullname) {
        Seasion.fullname = fullname;
    }

    public static String getStatus() {
        return status;
    }

    public static void setStatus(String status) {
        Seasion.status = status;
    }

    public static String getNama() {
        return Nama;
    }

    public static void setNama(String nama) {
        Seasion.Nama = nama;
    }
}
