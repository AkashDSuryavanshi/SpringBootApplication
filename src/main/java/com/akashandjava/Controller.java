package com.akashandjava;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
	
	@Autowired
	Service service;
	
	@GetMapping("/iplteams")
	public List<IplTeam> iplteams() throws ClassNotFoundException, SQLException
	{
		List<IplTeam> iplteams=service.getiplteams();
		return iplteams;
	}
	
	@PostMapping("/iplteams")
	public String insertiplteams(@RequestBody IplTeam iplTeam) throws ClassNotFoundException, SQLException
	{
		String msg= service.saveiplteams(iplTeam);
		return msg;
	}
	@PutMapping("/iplteams/{teamCaptain}/{teamName}")
	public String update(@PathVariable String teamCaptain,@PathVariable String teamName) throws ClassNotFoundException, SQLException
	{
		String msg=service.update(teamCaptain, teamName);
		return msg;
	}
	
	@PutMapping("/iplteams")
	public String update(@RequestBody IplTeam iplTeam) throws ClassNotFoundException, SQLException
	{
		String msg=service.updateAll(iplTeam);
		return msg;
	}
}
