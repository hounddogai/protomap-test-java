package com.acme.finance.regreport.attestation.threshold;

/** Where a attestation threshold is in its life cycle. */
public enum AttestationThresholdStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    AttestationThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
