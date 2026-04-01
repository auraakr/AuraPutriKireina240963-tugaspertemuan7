/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.enkapsulasi;
import java.util.Random;
/**
 *
 * @author HYPE AMD
 */
public class Enkapsulasi {

    public static void main(String[] args) {
        int[] numbers = new int[100000];
        Random rand = new Random();
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = rand.nextInt(100000);
        }
        
        StopWatch sw = new StopWatch();
        
        System.out.println("Memulai pengurutan menggunakan selection sort. ");
        sw.start();
        
        selectionSort(numbers);
        
        sw.stop();
        
        System.out.println("Pengurutan selesai.");
        System.out.println("Waktu yang dibutuhkan: " + sw.getElapsedTime() + " milidetik.");
    }
    
    public static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[min]) {
                    min = j;
                }
            }
            
            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
        }
            
    }
}
