package com.akashandjava;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Repository;
@Repository
public class Dao {

	//database related code
	
	public ArrayList<IplTeam> getIplTeam() throws ClassNotFoundException, SQLException
	{
		ArrayList<IplTeam> al=new ArrayList<IplTeam>();
		Connection con= DBconnection.DBconnect();
		
		Statement st= con.createStatement();
		ResultSet rs= st.executeQuery("select * from iplteams");
		while(rs.next())
		{
			String teamName= rs.getString("teamName");
			int teamtrophies= rs.getInt("teamtrophies");
			String teamOwner= rs.getString("teamOwner");
			String teamCaptain= rs.getString("teamCaptain");
			
			IplTeam iplteams=new IplTeam(teamName, teamtrophies, teamOwner, teamCaptain);
			al.add(iplteams);
		}
		return al;
	}
	
	public String insertiplteams(IplTeam iplTeam) throws ClassNotFoundException, SQLException
	{
		Connection con= DBconnection.DBconnect();
		PreparedStatement pst= con.prepareStatement("insert into iplteams values(?,?,?,?)");
		pst.setString(1, iplTeam.getTeamName());
		pst.setInt(2, iplTeam.getTropphies());
		pst.setString(3, iplTeam.getTeamOwnerName());
		pst.setString(4, iplTeam.getTeamCaptainName());
		
		pst.executeUpdate();
		
		return "Data has been inserted";
		
	}
	public String update(String teamCaptain,String teamName) throws ClassNotFoundException, SQLException
	{
		Connection con=DBconnection.DBconnect();
		PreparedStatement pst= con.prepareStatement("update iplteams set teamCaptain=? where teamName=?");
		
		pst.setString(1, teamCaptain);
		pst.setString(2, teamName);
		pst.executeUpdate();
		return "Data updated successfully";
	}
	
	public String updateAll(IplTeam iplteam) throws ClassNotFoundException, SQLException
	{
		Connection con=DBconnection.DBconnect();
		PreparedStatement pst= con.prepareStatement("update iplteams set teamCaptain=?,teamOwner=?,teamtrophies=? where teamName=?");
		
		pst.setString(1, iplteam.getTeamCaptainName());
		pst.setString(2, iplteam.getTeamOwnerName());
		pst.setInt(3, iplteam.getTropphies());
		pst.setString(4, iplteam.getTeamName());
		pst.executeUpdate();
		return "Data updated successfully";
	}
	
}
