package edu.kh.jdbc.comon;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.Properties;
import java.util.Scanner;

public class CreateXMLFile {

	public static void main(String[] args) {
		
		Scanner sc = null;
		FileOutputStream fos = null;
		
		try {
			
			 sc = new Scanner(System.in);
			
			System.out.println("생성할 파일 이름 : ");
			String fileName =sc.next();
			
			Properties prop = new Properties();
			
			 fos = new FileOutputStream (fileName + ".xml");
		
			prop.storeToXML(fos, fileName + ".xml file!!!");
			
			System.out.println(fileName + ".xml 파일 생성 완료");
		
		} catch (Exception e) {
			System.out.println("xml 파일 생성 중 예외 발생");
			e.printStackTrace();
		}finally {
			
			try {
				if(fos != null) fos.close();
				if(sc != null) sc.close();
				
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		}
		
		
	}

}
