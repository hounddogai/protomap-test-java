package com.acme.finance.regreport.attestation.threshold;

/** Where a attestation baseline is in its life cycle. */
public enum AttestationBaselineStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AttestationBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
