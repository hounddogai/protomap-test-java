package com.acme.finance.regreport.attestation.mapping;

/** Where a adaptive attestation policy is in its life cycle. */
public enum AdaptiveAttestationPolicyStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    AdaptiveAttestationPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
