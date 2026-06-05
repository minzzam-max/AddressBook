package com.mbc.addr.file;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import com.mbc.addr.dto.AddressBookDto;

public class FileProc {
	private String dirPath = "D://report0604" ;
	private String filePath = "D://report0604/AddressBook.txt";

	
	// 데이터 저장
	public void data_save(List<AddressBookDto> dto) throws IOException {
		// 폴더 생성
		File dir = new File(dirPath);
	    if (!dir.exists()) {
	        dir.mkdirs();
	    }

	    // 2. 파일이 없으면 생성
	    File file = new File(filePath);
	    if (!file.exists()) {
	        file.createNewFile(); // 파일 생성
	    }
	    
	    // 데이터 저장
		FileWriter fw = new FileWriter(filePath);
		for (int i = 0; i < dto.size(); i++) {
			fw.write(dto.get(i).toString());
		}
		fw.close();
	}
	
	// 데이터 불러오기 - 파일 속 데이터들을 리스트에 삽입
	public void data_load() throws IOException {
	
		}
	
}
