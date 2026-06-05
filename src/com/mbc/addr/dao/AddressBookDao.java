package com.mbc.addr.dao;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.mbc.addr.dto.AddressBookDto;
import com.mbc.addr.file.FileProc;

public class AddressBookDao implements AddressBookDaoInterface {
	
	Scanner sc = new Scanner(System.in);
	protected List<AddressBookDto> list = new ArrayList<AddressBookDto>();
	private FileProc fi = new FileProc();
	
	public AddressBookDao() {
		list.add(new AddressBookDto("홍길동", 24, "010-1234-1234", "서울광역시", "예시1"));
		list.add(new AddressBookDto("성춘향", 19, "010-2345-2345", "부산광역시", "예시2"));
		list.add(new AddressBookDto("일지매", 35, "010-3456-3456", "인천광역시", "예시3"));
	}

//	추가
	public void insert() {
		System.out.println("----주소록 추가---- ");
		
		System.out.print("이름 = ");
		String name = sc.next();
		
		System.out.print("나이 = ");
		int age = sc.nextInt();
		
		System.out.print("전화번호 = ");
		String phone = sc.next();
		
		System.out.print("주소 = ");
		String address = sc.nextLine();
		
		System.out.print("메모 = ");
		String memo = sc.nextLine();
		
		list.add(new AddressBookDto(name, age, phone, address, memo));
		System.out.println("추가가 완료되었습니다.\n");
	}

//	삭제
	public void delete() {
		System.out.println("----주소록 삭제----");
		int remove_name = search();
		list.remove(remove_name);
		System.out.println("삭제가 완료되었습니다.\n");
	}

//	검색 - 주소, 메모로 찾기 아직 못함
	public void select() {
		System.out.println("----주소록 검색----");
		int search_result = searchMore();
		if(search_result == -1) {
			System.out.println("데이터를 찾을 수 없습니다.\n");
		}
		else {
		System.out.print("검색 결과 = ");
		System.out.println(list.get(search_result));
		}
	}

//	수정
	public void update() {
		System.out.println("----주소록 수정----");
		int update_index = search();
	
		if(update_index == -1) {
			System.out.print("데이터를 찾을 수 없습니다.");
				
		}
		else {
			AddressBookDto update = list.get(update_index);
			
			System.out.println("수정할 정보를 선택해주세요.");
			System.out.println("1.이름");
			System.out.println("2.나이");
			System.out.println("3.전화번호");
			System.out.println("4.주소");
			System.out.println("5.메모");
			System.out.println("번호: ");
			int num = sc.nextInt();
			
			switch(num) {
				case 1: {
					System.out.print("이름: ");
					update.setName(sc.next());
					System.out.println("수정이 완료되었습니다.");
					break;
				}
				case 2:{
					System.out.print("나이: ");
					update.setAge(sc.nextInt());
					System.out.println("수정이 완료되었습니다.");
					break;
				}
				case 3:{
					System.out.print("전화번호: ");
					update.setPhone(sc.next());
					System.out.println("수정이 완료되었습니다.");
					break;
				}
				case 4:{
					System.out.print("주소: ");
					update.setAddress(sc.nextLine());
					System.out.println("수정이 완료되었습니다.");
					break;
				}
				case 5:{
					System.out.print("메모: ");
					update.setMemo(sc.nextLine());
					System.out.println("수정이 완료되었습니다.");
					break;
				}
			}
		}
	}

//	모두 출력
	public void allprint() {
		System.out.println("----주소록----");
		for (int i = 0; i < list.size(); i++) {
			System.out.print(list.get(i));
		}
	}

//	데이터 저장
	public void fileSave() throws IOException {
		fi.data_save(list);
		System.out.println("파일 저장이 완료되었습니다.");
		System.out.println("파일 경로: D://report0604/AddressBook");
	}
	
	public void fileLoad() {
		
	}
//	검색 함수	
	public int search() {
		System.out.print("이름: ");
		String name = sc.next();
		
		int index = -1;
		
		for (int i = 0; i < list.size(); i++) {
			 AddressBookDto dto = list.get(i);
			if(name.equals(dto.getName())) {
				index = i;
				break;
			}
		}
		return index;
	}
	
	public int searchMore() {
		System.out.print("검색할 이름 또는 주소 또는 메모 입력: ");
		String search = sc.next();
		
		int index = -1;
		
		for (int i = 0; i < list.size(); i++) {
			 AddressBookDto dto = list.get(i);
			if(search.equals(dto.getName())) {
				index = i;
				break;
			}
			else if(search.equals(dto.getAddress())) {
				index = i;
				break;
			}
			else if(search.equals(dto.getMemo())) {
				index = i;
				break;
			}
		}
		return index;
	}
}
