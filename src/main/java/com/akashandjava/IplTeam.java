package com.akashandjava;

public class IplTeam {
	
	String teamName;
	int tropphies;
	String teamOwnerName;
	String teamCaptainName;
	
	public IplTeam(String teamName, int tropphies, String teamOwnerName, String teamCaptainName) {
		super();
		this.teamName = teamName;
		this.tropphies = tropphies;
		this.teamOwnerName = teamOwnerName;
		this.teamCaptainName = teamCaptainName;
	}
	@Override
	public String toString() {
		return "IplTeam [teamName=" + teamName + ", tropphies=" + tropphies + ", teamOwnerName=" + teamOwnerName
				+ ", teamCaptainName=" + teamCaptainName + "]";
	}
	public String getTeamName() {
		return teamName;
	}
	public void setTeamName(String teamName) {
		this.teamName = teamName;
	}
	public int getTropphies() {
		return tropphies;
	}
	public void setTropphies(int tropphies) {
		this.tropphies = tropphies;
	}
	public String getTeamOwnerName() {
		return teamOwnerName;
	}
	public void setTeamOwnerName(String teamOwnerName) {
		this.teamOwnerName = teamOwnerName;
	}
	public String getTeamCaptainName() {
		return teamCaptainName;
	}
	public void setTeamCaptainName(String teamCaptainName) {
		this.teamCaptainName = teamCaptainName;
	}
	public IplTeam() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	

}
