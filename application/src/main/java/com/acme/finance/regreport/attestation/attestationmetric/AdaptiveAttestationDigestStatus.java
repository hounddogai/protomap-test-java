package com.acme.finance.regreport.attestation.attestationmetric;

/** Where a adaptive attestation digest is in its life cycle. */
public enum AdaptiveAttestationDigestStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    AdaptiveAttestationDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
