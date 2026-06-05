package com.mbc.addr.dao;

import java.io.IOException;

public interface AddressBookDaoInterface {
	
	public void insert();
	public void delete();
	public void select();
	public void update();
	public void allprint();
	public void fileSave() throws IOException;
}
