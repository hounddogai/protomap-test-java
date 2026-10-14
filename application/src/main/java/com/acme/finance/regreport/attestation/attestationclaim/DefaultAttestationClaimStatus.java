package com.acme.finance.regreport.attestation.attestationclaim;

/** Where a default attestation claim is in its life cycle. */
public enum DefaultAttestationClaimStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    DefaultAttestationClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
