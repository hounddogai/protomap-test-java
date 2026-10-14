package com.acme.finance.regreport.attestation.attestationthreshold;

/** Where a capped attestation threshold is in its life cycle. */
public enum CappedAttestationThresholdStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CappedAttestationThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
