package baitapbuoi9;

import java.util.Scanner;


public class BaiTap8 {
	public static void main(String[] args) {
		//Bài tập 1
		//bai1();
		//Bài tập 2
		//bai2();
		//Bài tập 3
		//bai3();
		//Bài tập 4
		//bai4();
		//Bài tập 5
		//bai5();
		//Bài tập 6
		//bai6();
		//Bài tập 7
		//bai7();
		//Bài tập 8
		//bai8();
	}
	
	public static void bai1 () {
		System.out.println("Bài tập 1");
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập vào số nguyên");
		int n = scanner.nextInt();
		if(n >= 0) System.out.println("Đây là số nguyên dương");
		else System.out.println("Đây là số nguyên âm");
		
		//Bài 1.1:
		if(n % 2 == 0) System.out.println("Số chẵn");
		else System.out.println("Số lẻ");
		
		//Bài 1.2:
		int isPrime = 0;
		for(int i = 2; i < n/2 +1; i++) {
			if(n%i == 0) {
				isPrime++;
				break;
			}
		}
		if(n < 2) System.out.println("Không phải số nguyên tố");
		else {
			if(isPrime == 0) System.out.println("Số nguyên tố");
			else System.out.println("Không phải số nguyên tố");
		}	
	}
	
	public static void bai2() {
		System.out.println("Bài tập 2");
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập số nguyên từ 1 đến 10");
		int n2 = scanner.nextInt();
		switch(n2) {
			case 1:
				System.out.println("Một");
				break;
			case 2:
				System.out.println("Hai");
				break;
			case 3:
				System.out.println("Ba");
				break;
			case 4:
				System.out.println("Bốn");
				break;
			case 5:
				System.out.println("Năm");
				break;
			case 6:
				System.out.println("Sáu");
				break;
			case 7:
				System.out.println("Bảy");
				break;
			case 8:
				System.out.println("Tám");
				break;
			case 9:
				System.out.println("Chín");
				break;
			case 10:
				System.out.println("Mười");
				break;
			default:
				System.out.println("Số nhập vào không hợp lệ");
		}
	}
	
	public static void bai3() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Bài tập 3");
		System.out.println("Nhập vào số nguyên dương n để tính tổng các số chẵn từ 0 đến n");
		int n3 = scanner.nextInt();
		int kq3 = 0;
		for(int i=2; i <= n3; i+=2) {
			kq3 += i;
		}
		System.out.println("Tổng các số chẵn từ 0 đến n là: " + kq3);
	}
	
	public static void bai4() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Bài tập 4");
		System.out.println("Nhập vào n");
		int n4 = scanner.nextInt();
		double sum4 = 0;
		for(int i = 0; i<n4; i++) {
			System.out.println("Nhập phần tử thứ " + i);
			sum4 += scanner.nextInt();
		}
		System.out.println("Giá trị trung bình của mảng này là: " + sum4/n4);
	}
	
	public static void bai5() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Bài tập 5");
		System.out.println("Nhập vào số phần tử");
		int n = scanner.nextInt();
		int [] mang = new int [n];
		for(int i = 0; i<n; i++) {
			System.out.println("Nhập phần tử thứ " + i);
			mang[i] += scanner.nextInt();
		}
		int max = mang[0];
		int min = mang[0];
		
		for(int i = 1; i<n; i++) {
			if(max < mang[i]) max = mang[i];
			if(min > mang[i]) min = mang[i];
		}
		System.out.println("Số lớn nhất của mảng là: " + max);
		System.out.println("Số nhỏ nhất của mảng là: " + min);
	}
	
	public static void bai6() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Bài tập 6");
		System.out.println("Nhập vào chiều rộng của hình vuông");
		int canh = scanner.nextInt();
		System.out.println("Diện tích của hình vuông là: " + tinhDienTich(canh));
		System.out.println("Chu vi của hình vuông là: " + tinhChuVi(canh));
	}
	public static int tinhDienTich(int canh) {
		return canh*canh;
	}
	public static int tinhChuVi(int canh) {
		return canh*4;
	}
	
	public static void bai7() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Bài tập 7");
		System.out.println("Nhập vào số phần tử");
		int n = scanner.nextInt();
		int [] mang = new int [n];
		for(int i = 0; i<n; i++) {
			System.out.println("Nhập phần tử thứ " + i);
			mang[i] += scanner.nextInt();
		}
		System.out.print("Mảng vừa nhập là: ");
		for(int i=0; i<n; i++)
			System.out.print(mang[i] + " ");
	}
	
	public static void bai8() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Bài tập 8");
		System.out.println("Nhập vào số phần tử");
		int n = scanner.nextInt();
		int [] mang = new int [n];
		for(int i = 0; i<n; i++) {
			System.out.println("Nhập phần tử thứ " + i);
			mang[i] += scanner.nextInt();
		}
		System.out.print("Các phần tử là số chẵn là: ");
		for(int i=0; i< n; i++) {
			if(mang[i] % 2 == 0) System.out.print(mang[i] + " ");
		}
	}
}
