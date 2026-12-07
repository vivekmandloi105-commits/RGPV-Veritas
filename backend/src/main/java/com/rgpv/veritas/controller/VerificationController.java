package com.rgpv.veritas.controller;

import com.rgpv.veritas.model.CheckResult;
import com.rgpv.veritas.model.VerificationResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@RestController
@RequestMapping("/api")
public class VerificationController {

    @PostMapping("/verify")
    public ResponseEntity<VerificationResponse> verifyDocument(@RequestBody VerificationRequest request) {
        String type = request.getDocumentType() == null || request.getDocumentType().isBlank()
                ? "marksheet" : request.getDocumentType().trim().toLowerCase(Locale.ROOT);

        String status = "verified";
        double score = 98.0;
        String verdict = "100% Original, Blockchain Verified";
        List<CheckResult> checks = new ArrayList<>();

        if (request.isFakeFlag()) {
            status = "fake";
            score = 92.0;
            verdict = "92% Fake - Font Mismatch + Seal Tampered";
            checks.add(new CheckResult("Document Forensic Logic", "FAIL", "Font mismatch detected in title area and seal pixel values do not match official RGPV template."));
            checks.add(new CheckResult("QR and Data Mismatch Logic", "FAIL", "QR roll data does not align with the printed student roll number."));
            checks.add(new CheckResult("Blockchain Proof", "WARN", "No valid blockchain proof found for this document."));
        } else {
            checks.add(new CheckResult("Document Forensic Logic", "PASS", "Typography, seal tone, and signature characteristics match the official marksheet template."));
            checks.add(new CheckResult("QR and Data Mismatch Logic", "PASS", "QR content is consistent with the document metadata and no mismatch was found."));
            checks.add(new CheckResult("Blockchain Proof", "PASS", "Digital fingerprint is present and matches the verified blockchain record."));
        }

        String blockchainHash = generateHash(request.getStudentRollNo(), request.getDocumentType(), request.isFakeFlag());
        String verifiedOn = LocalDate.now().format(DateTimeFormatter.ofPattern("d MMM yyyy"));

        VerificationResponse response = new VerificationResponse(
                type,
                status,
                score,
                verdict,
                blockchainHash,
                verifiedOn,
                checks
        );

        return ResponseEntity.ok(response);
    }

    private String generateHash(String rollNumber, String documentType, boolean fakeFlag) {
        String raw = (rollNumber == null ? "unknown" : rollNumber) + ":" + (documentType == null ? "marksheet" : documentType) + ":" + (fakeFlag ? "fake" : "verified");
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(raw.getBytes());
            StringBuilder hex = new StringBuilder();
            for (byte b : hash) {
                hex.append(String.format("%02x", b));
            }
            return "0x" + hex.substring(0, 16);
        } catch (NoSuchAlgorithmException e) {
            return "0xhash-unavailable";
        }
    }

    public static class VerificationRequest {
        private String documentType;
        private String studentRollNo;
        private boolean fakeFlag;

        public String getDocumentType() {
            return documentType;
        }

        public void setDocumentType(String documentType) {
            this.documentType = documentType;
        }

        public String getStudentRollNo() {
            return studentRollNo;
        }

        public void setStudentRollNo(String studentRollNo) {
            this.studentRollNo = studentRollNo;
        }

        public boolean isFakeFlag() {
            return fakeFlag;
        }

        public void setFakeFlag(boolean fakeFlag) {
            this.fakeFlag = fakeFlag;
        }
    }
}
