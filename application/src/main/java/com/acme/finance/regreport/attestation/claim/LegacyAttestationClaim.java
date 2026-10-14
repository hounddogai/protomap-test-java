package com.acme.finance.regreport.attestation.claim;

import com.acme.finance.kit.text.Text;

/** A legacy attestation claim. Its code is unique within a tenant. */
public final class LegacyAttestationClaim {
    private final String code;
    private final String label;
    private final String checksum;
    private final String name;
    private final int batchSize;
    private final int windowDays;
    private final String summary;
    private LegacyAttestationClaimStatus status;

    public LegacyAttestationClaim(
            String code,
            String label,
            String checksum,
            String name,
            int batchSize,
            int windowDays,
            String summary,
            LegacyAttestationClaimStatus status) {
        this.code = code;
        this.label = label;
        this.checksum = checksum;
        this.name = name;
        this.batchSize = batchSize;
        this.windowDays = windowDays;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getName() {
        return name;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getSummary() {
        return summary;
    }

    public LegacyAttestationClaimStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyAttestationClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyAttestationClaimStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == LegacyAttestationClaimStatus.FAILED;
            }
            case RUNNING -> {
                return next == LegacyAttestationClaimStatus.DONE || next == LegacyAttestationClaimStatus.FAILED;
            }
            case DONE -> {
                return next == LegacyAttestationClaimStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LegacyAttestationClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy attestation claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "legacy attestation claim", code);
    }

    public double effectiveTotal() {
        return Math.round(((double) batchSize + (double) windowDays) * 100.0) / 100.0;
    }

    public LegacyAttestationClaim copy() {
        return new LegacyAttestationClaim(code, label, checksum, name, batchSize, windowDays, summary, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
