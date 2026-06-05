package com.mbc.addr.main;

import java.io.IOException;
import java.util.Scanner;
import com.mbc.addr.dao.AddressBookDao;
import com.mbc.addr.dao.AddressBookDaoInterface;
import com.mbc.addr.file.FileProc;

public class Main {

	public static void main(String[] args) throws IOException {
		
		Scanner sc = new Scanner(System.in);
		
		AddressBookDaoInterface dao = new AddressBookDao();
		FileProc fp = new FileProc();
		
		// menu
		
		// 1.추가
		// 2.삭제
		// 3.검색 - 이름
		// 4.검색 = 주소 or 메모
		// 5.수정
		// 6.모두출력
		// 7.데이터 저장
		
		while(true) {
			System.out.println("=======주소록=======");
			System.out.println("메뉴를 선택하세요");
			System.out.println("1. 정보 추가");
			System.out.println("2. 정보 삭제");
			System.out.println("3. 정보 검색");
			System.out.println("4. 정보 수정");
			System.out.println("5. 모두 출력");
			System.out.println("6. 데이터 저장");
			System.out.print("작업: ");
			int work = sc.nextInt();
			
			switch(work) {
				case 1:{
					dao.insert();
					break;
				}
				case 2:{
					dao.delete();
					break;
				}
				case 3:{
					dao.select();
					break;
				}
				case 4:{
					dao.update();
					break;
				}
				case 5:{
					dao.allprint();
					break;
				}
				case 6:{
					dao.fileSave();
				}
			}
		}
	}
}
