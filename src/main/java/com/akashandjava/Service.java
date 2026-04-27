package com.akashandjava;

import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
@org.springframework.stereotype.Service
public class Service {

	@Autowired
	Dao dao;
	
	public List<IplTeam> getiplteams() throws ClassNotFoundException, SQLException
	{
		List<IplTeam> list=dao.getIplTeam();
		return list;
	}
	
	public String saveiplteams(IplTeam iplTeam) throws ClassNotFoundException, SQLException
	{
		String msg= dao.insertiplteams(iplTeam);
		return msg;
	}
	
	public String update(String teamCaptain,String teamName) throws ClassNotFoundException, SQLException
	{
		String msg=dao.update(teamCaptain,teamName);
		return msg;
	}
	public String updateAll(IplTeam iplTeam) throws ClassNotFoundException, SQLException
	{
		String msg=dao.updateAll(iplTeam);
		return msg;
	}
}
