package com.test1;

public class CertAuthRegistryCharts {
	private Integer chartCode;
	private String certType;
	private boolean revisionUpdated;
	private Integer currentRevision;
	private String status;
	private String appVersion;
	private Integer installCode;
	private Integer relativeDependencies;
	private String desiredVersion;
	private Integer cartRepository;
	private String buildConditions;
	private String localInstallationStatus;

	public CertAuthRegistryCharts() {

	}

	public CertAuthRegistryCharts(Integer chartCode, String certType, boolean revisionUpdated, Integer currentRevision,
			String status, String appVersion, Integer installCode, Integer relativeDependencies, String desiredVersion,
			Integer cartRepository, String buildConditions, String localInstallationStatus) {
		super();
		this.chartCode = chartCode;
		this.certType = certType;
		this.revisionUpdated = revisionUpdated;
		this.currentRevision = currentRevision;
		this.status = status;
		this.appVersion = appVersion;
		this.installCode = installCode;
		this.relativeDependencies = relativeDependencies;
		this.desiredVersion = desiredVersion;
		this.cartRepository = cartRepository;
		this.buildConditions = buildConditions;
		this.localInstallationStatus = localInstallationStatus;
	}

	public Integer getChartCode() {
		return chartCode;
	}

	public void setChartCode(Integer chartCode) {
		this.chartCode = chartCode;
	}

	public String getCertType() {
		return certType;
	}

	public void setCertType(String certType) {
		this.certType = certType;
	}

	public boolean isRevisionUpdated() {
		return revisionUpdated;
	}

	public void setRevisionUpdated(boolean revisionUpdated) {
		this.revisionUpdated = revisionUpdated;
	}

	public Integer getCurrentRevision() {
		return currentRevision;
	}

	public void setCurrentRevision(Integer currentRevision) {
		this.currentRevision = currentRevision;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getAppVersion() {
		return appVersion;
	}

	public void setAppVersion(String appVersion) {
		this.appVersion = appVersion;
	}

	public Integer getInstallCode() {
		return installCode;
	}

	public void setInstallCode(Integer installCode) {
		this.installCode = installCode;
	}

	public Integer getRelativeDependencies() {
		return relativeDependencies;
	}

	public void setRelativeDependencies(Integer relativeDependencies) {
		this.relativeDependencies = relativeDependencies;
	}

	public String getDesiredVersion() {
		return desiredVersion;
	}

	public void setDesiredVersion(String desiredVersion) {
		this.desiredVersion = desiredVersion;
	}

	public Integer getCartRepository() {
		return cartRepository;
	}

	public void setCartRepository(Integer cartRepository) {
		this.cartRepository = cartRepository;
	}

	public String getBuildConditions() {
		return buildConditions;
	}

	public void setBuildConditions(String buildConditions) {
		this.buildConditions = buildConditions;
	}

	public String getLocalInstallationStatus() {
		return localInstallationStatus;
	}

	public void setLocalInstallationStatus(String localInstallationStatus) {
		this.localInstallationStatus = localInstallationStatus;
	}

}
