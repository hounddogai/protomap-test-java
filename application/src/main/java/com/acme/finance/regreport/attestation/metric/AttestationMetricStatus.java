package com.acme.finance.regreport.attestation.metric;

/** Where a attestation metric is in its life cycle. */
public enum AttestationMetricStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AttestationMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
