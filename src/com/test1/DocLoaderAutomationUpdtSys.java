package com.test1;

public class DocLoaderAutomationUpdtSys {
	private Integer enterpriseCode;
	private Integer docLoaderConsoleCode;
	private String docLoaderConsoleCodePosition;
	private String docLoaderConsoleCodeLength;
	private String docLoaderConsoleDigitsPosition;
	private String docLoaderConsoleDigitsLength;
	private boolean fileHoldingPosition;
	private String fileLength;
	private String requiredMetaPosition;
	private String requiredMetaLength;
	private String delAllowed;
	private String forceDel;
	private String purgeSpaceName;
	private String futureDatedCode;

	public DocLoaderAutomationUpdtSys() {

	}

	public DocLoaderAutomationUpdtSys(Integer enterpriseCode, Integer docLoaderConsoleCode,
			String docLoaderConsoleCodePosition, String docLoaderConsoleCodeLength,
			String docLoaderConsoleDigitsPosition, String docLoaderConsoleDigitsLength, boolean fileHoldingPosition,
			String fileLength, String requiredMetaPosition, String requiredMetaLength, String delAllowed,
			String forceDel, String purgeSpaceName, String futureDatedCode) {
		super();
		this.enterpriseCode = enterpriseCode;
		this.docLoaderConsoleCode = docLoaderConsoleCode;
		this.docLoaderConsoleCodePosition = docLoaderConsoleCodePosition;
		this.docLoaderConsoleCodeLength = docLoaderConsoleCodeLength;
		this.docLoaderConsoleDigitsPosition = docLoaderConsoleDigitsPosition;
		this.docLoaderConsoleDigitsLength = docLoaderConsoleDigitsLength;
		this.fileHoldingPosition = fileHoldingPosition;
		this.fileLength = fileLength;
		this.requiredMetaPosition = requiredMetaPosition;
		this.requiredMetaLength = requiredMetaLength;
		this.delAllowed = delAllowed;
		this.forceDel = forceDel;
		this.purgeSpaceName = purgeSpaceName;
		this.futureDatedCode = futureDatedCode;
	}

	public Integer getEnterpriseCode() {
		return enterpriseCode;
	}

	public void setEnterpriseCode(Integer enterpriseCode) {
		this.enterpriseCode = enterpriseCode;
	}

	public Integer getDocLoaderConsoleCode() {
		return docLoaderConsoleCode;
	}

	public void setDocLoaderConsoleCode(Integer docLoaderConsoleCode) {
		this.docLoaderConsoleCode = docLoaderConsoleCode;
	}

	public String getDocLoaderConsoleCodePosition() {
		return docLoaderConsoleCodePosition;
	}

	public void setDocLoaderConsoleCodePosition(String docLoaderConsoleCodePosition) {
		this.docLoaderConsoleCodePosition = docLoaderConsoleCodePosition;
	}

	public String getDocLoaderConsoleCodeLength() {
		return docLoaderConsoleCodeLength;
	}

	public void setDocLoaderConsoleCodeLength(String docLoaderConsoleCodeLength) {
		this.docLoaderConsoleCodeLength = docLoaderConsoleCodeLength;
	}

	public String getDocLoaderConsoleDigitsPosition() {
		return docLoaderConsoleDigitsPosition;
	}

	public void setDocLoaderConsoleDigitsPosition(String docLoaderConsoleDigitsPosition) {
		this.docLoaderConsoleDigitsPosition = docLoaderConsoleDigitsPosition;
	}

	public String getDocLoaderConsoleDigitsLength() {
		return docLoaderConsoleDigitsLength;
	}

	public void setDocLoaderConsoleDigitsLength(String docLoaderConsoleDigitsLength) {
		this.docLoaderConsoleDigitsLength = docLoaderConsoleDigitsLength;
	}

	public boolean isFileHoldingPosition() {
		return fileHoldingPosition;
	}

	public void setFileHoldingPosition(boolean fileHoldingPosition) {
		this.fileHoldingPosition = fileHoldingPosition;
	}

	public String getFileLength() {
		return fileLength;
	}

	public void setFileLength(String fileLength) {
		this.fileLength = fileLength;
	}

	public String getRequiredMetaPosition() {
		return requiredMetaPosition;
	}

	public void setRequiredMetaPosition(String requiredMetaPosition) {
		this.requiredMetaPosition = requiredMetaPosition;
	}

	public String getRequiredMetaLength() {
		return requiredMetaLength;
	}

	public void setRequiredMetaLength(String requiredMetaLength) {
		this.requiredMetaLength = requiredMetaLength;
	}

	public String getDelAllowed() {
		return delAllowed;
	}

	public void setDelAllowed(String delAllowed) {
		this.delAllowed = delAllowed;
	}

	public String getForceDel() {
		return forceDel;
	}

	public void setForceDel(String forceDel) {
		this.forceDel = forceDel;
	}

	public String getPurgeSpaceName() {
		return purgeSpaceName;
	}

	public void setPurgeSpaceName(String purgeSpaceName) {
		this.purgeSpaceName = purgeSpaceName;
	}

	public String getFutureDatedCode() {
		return futureDatedCode;
	}

	public void setFutureDatedCode(String futureDatedCode) {
		this.futureDatedCode = futureDatedCode;
	}

}
