package com.acme.finance.regreport.attestation.attestationclaim;

/** Where a seasonal attestation reservation is in its life cycle. */
public enum SeasonalAttestationReservationStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    SeasonalAttestationReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
