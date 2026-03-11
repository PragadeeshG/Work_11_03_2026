package com.test1;

public class DocLoaderAutomationUpdtSysAuth {
	private Integer docLoaderConsoleId;
	private String docLoaderConsoleOwner;
	private boolean activeAccount;
	private Integer docLoaderConsoleTypeId;
	private String docLoaderConsoleType;
	private String docLoaderConsoleStatus;
	private Integer docLoaderConsoleDescription;
	private Integer authorizerCount;
	private String authCountry;
	private Integer authRegionCode;
	private String exceptions;
	private String status;
	private String remarks;

	public DocLoaderAutomationUpdtSysAuth() {

	}

	public DocLoaderAutomationUpdtSysAuth(Integer docLoaderConsoleId, String docLoaderConsoleOwner,
			boolean activeAccount, Integer docLoaderConsoleTypeId, String docLoaderConsoleType,
			String docLoaderConsoleStatus, Integer docLoaderConsoleDescription, Integer authorizerCount,
			String authCountry, Integer authRegionCode, String exceptions, String status, String remarks) {
		super();
		this.docLoaderConsoleId = docLoaderConsoleId;
		this.docLoaderConsoleOwner = docLoaderConsoleOwner;
		this.activeAccount = activeAccount;
		this.docLoaderConsoleTypeId = docLoaderConsoleTypeId;
		this.docLoaderConsoleType = docLoaderConsoleType;
		this.docLoaderConsoleStatus = docLoaderConsoleStatus;
		this.docLoaderConsoleDescription = docLoaderConsoleDescription;
		this.authorizerCount = authorizerCount;
		this.authCountry = authCountry;
		this.authRegionCode = authRegionCode;
		this.exceptions = exceptions;
		this.status = status;
		this.remarks = remarks;
	}

	public Integer getDocLoaderConsoleId() {
		return docLoaderConsoleId;
	}

	public void setDocLoaderConsoleId(Integer docLoaderConsoleId) {
		this.docLoaderConsoleId = docLoaderConsoleId;
	}

	public String getDocLoaderConsoleOwner() {
		return docLoaderConsoleOwner;
	}

	public void setDocLoaderConsoleOwner(String docLoaderConsoleOwner) {
		this.docLoaderConsoleOwner = docLoaderConsoleOwner;
	}

	public boolean isActiveAccount() {
		return activeAccount;
	}

	public void setActiveAccount(boolean activeAccount) {
		this.activeAccount = activeAccount;
	}

	public Integer getDocLoaderConsoleTypeId() {
		return docLoaderConsoleTypeId;
	}

	public void setDocLoaderConsoleTypeId(Integer docLoaderConsoleTypeId) {
		this.docLoaderConsoleTypeId = docLoaderConsoleTypeId;
	}

	public String getDocLoaderConsoleType() {
		return docLoaderConsoleType;
	}

	public void setDocLoaderConsoleType(String docLoaderConsoleType) {
		this.docLoaderConsoleType = docLoaderConsoleType;
	}

	public String getDocLoaderConsoleStatus() {
		return docLoaderConsoleStatus;
	}

	public void setDocLoaderConsoleStatus(String docLoaderConsoleStatus) {
		this.docLoaderConsoleStatus = docLoaderConsoleStatus;
	}

	public Integer getDocLoaderConsoleDescription() {
		return docLoaderConsoleDescription;
	}

	public void setDocLoaderConsoleDescription(Integer docLoaderConsoleDescription) {
		this.docLoaderConsoleDescription = docLoaderConsoleDescription;
	}

	public Integer getAuthorizerCount() {
		return authorizerCount;
	}

	public void setAuthorizerCount(Integer authorizerCount) {
		this.authorizerCount = authorizerCount;
	}

	public String getAuthCountry() {
		return authCountry;
	}

	public void setAuthCountry(String authCountry) {
		this.authCountry = authCountry;
	}

	public Integer getAuthRegionCode() {
		return authRegionCode;
	}

	public void setAuthRegionCode(Integer authRegionCode) {
		this.authRegionCode = authRegionCode;
	}

	public String getExceptions() {
		return exceptions;
	}

	public void setExceptions(String exceptions) {
		this.exceptions = exceptions;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

}
