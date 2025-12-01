package com.test1;

public class CertAuthRegistryPackageManger {
	private String certType;
	private String packagesListed;
	private String fileFormat;
	private String yamlValidated;
	private String exampleChart;
	private String generateName;
	private String lastDeployed;
	private Integer revision;
	private String testSuite;
	private String notes;
	private String status;

	public CertAuthRegistryPackageManger() {

	}

	public CertAuthRegistryPackageManger(String certType, String packagesListed, String fileFormat,
			String yamlValidated, String exampleChart, String generateName, String lastDeployed, Integer revision,
			String testSuite, String notes, String status) {
		super();
		this.certType = certType;
		this.packagesListed = packagesListed;
		this.fileFormat = fileFormat;
		this.yamlValidated = yamlValidated;
		this.exampleChart = exampleChart;
		this.generateName = generateName;
		this.lastDeployed = lastDeployed;
		this.revision = revision;
		this.testSuite = testSuite;
		this.notes = notes;
		this.status = status;
	}

	public String getCertType() {
		return certType;
	}

	public void setCertType(String certType) {
		this.certType = certType;
	}

	public String getPackagesListed() {
		return packagesListed;
	}

	public void setPackagesListed(String packagesListed) {
		this.packagesListed = packagesListed;
	}

	public String getFileFormat() {
		return fileFormat;
	}

	public void setFileFormat(String fileFormat) {
		this.fileFormat = fileFormat;
	}

	public String getYamlValidated() {
		return yamlValidated;
	}

	public void setYamlValidated(String yamlValidated) {
		this.yamlValidated = yamlValidated;
	}

	public String getExampleChart() {
		return exampleChart;
	}

	public void setExampleChart(String exampleChart) {
		this.exampleChart = exampleChart;
	}

	public String getGenerateName() {
		return generateName;
	}

	public void setGenerateName(String generateName) {
		this.generateName = generateName;
	}

	public String getLastDeployed() {
		return lastDeployed;
	}

	public void setLastDeployed(String lastDeployed) {
		this.lastDeployed = lastDeployed;
	}

	public Integer getRevision() {
		return revision;
	}

	public void setRevision(Integer revision) {
		this.revision = revision;
	}

	public String getTestSuite() {
		return testSuite;
	}

	public void setTestSuite(String testSuite) {
		this.testSuite = testSuite;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
