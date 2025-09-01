/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas;

/**
 *
 * @author inicl
 */
public class Puppy {
    int puppyAge;// SRP: atribut hanya menyimpan data usia anak anjing
    
    public Puppy(String name){
        // SRP: konstruktor hanya bertugas menginisialisasi/mencetak nama
        System.out.println("Nama yg Terpilih adalah :" + name);
    }
    
    public void setAge(int age){
        // SRP: method ini khusus untuk mengubah umur (mutator)
       puppyAge = age;
    }
    
    public int getAge(){
        // SRP: method ini khusus untuk mengambil umur (accessor)
        // OCP: bisa ditambah fitur lain tanpa mengubah method yang sudah ada
        System.out.println("Puppy's age is :" + puppyAge);
        return puppyAge;
    }
    
    public static void main(String [] args){
        // SRP: main hanya bertugas membuat objek & menjalankan method
        Puppy myPuppy = new Puppy( "tommy" );
        
        // Memanggil method setAge (SRP: ubah data atribut)
        myPuppy.setAge(2);
        
        // Memanggil method getAge (SRP: akses data atribut)
        myPuppy.getAge();
        
        // OCP: jika ditambah atribut lain (misalnya berat), kode ini tidak perlu diubah
        System.out.println("Nilai Variabel :" + myPuppy.puppyAge);
    }
}
