package com.rgpv.veritas.model;

import java.util.List;

public class VerificationResponse {
    private String documentType;
    private String status;
    private double authenticityScore;
    private String verdict;
    private String blockchainHash;
    private String verifiedOn;
    private List<CheckResult> checks;

    public VerificationResponse() {
    }

    public VerificationResponse(String documentType, String status, double authenticityScore,
                               String verdict, String blockchainHash, String verifiedOn,
                               List<CheckResult> checks) {
        this.documentType = documentType;
        this.status = status;
        this.authenticityScore = authenticityScore;
        this.verdict = verdict;
        this.blockchainHash = blockchainHash;
        this.verifiedOn = verifiedOn;
        this.checks = checks;
    }

    public String getDocumentType() {
        return documentType;
    }

    public void setDocumentType(String documentType) {
        this.documentType = documentType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getAuthenticityScore() {
        return authenticityScore;
    }

    public void setAuthenticityScore(double authenticityScore) {
        this.authenticityScore = authenticityScore;
    }

    public String getVerdict() {
        return verdict;
    }

    public void setVerdict(String verdict) {
        this.verdict = verdict;
    }

    public String getBlockchainHash() {
        return blockchainHash;
    }

    public void setBlockchainHash(String blockchainHash) {
        this.blockchainHash = blockchainHash;
    }

    public String getVerifiedOn() {
        return verifiedOn;
    }

    public void setVerifiedOn(String verifiedOn) {
        this.verifiedOn = verifiedOn;
    }

    public List<CheckResult> getChecks() {
        return checks;
    }

    public void setChecks(List<CheckResult> checks) {
        this.checks = checks;
    }
}
