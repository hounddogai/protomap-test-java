package com.acme.finance.regreport.attestation.cycle;

/** Where a adaptive attestation slot is in its life cycle. */
public enum AdaptiveAttestationSlotStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    AdaptiveAttestationSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
