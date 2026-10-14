package com.acme.finance.regreport.attestation.cycle;

/** Where a batched attestation cycle is in its life cycle. */
public enum BatchedAttestationCycleStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    BatchedAttestationCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
