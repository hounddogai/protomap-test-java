package com.acme.finance.regreport.attestation.quota;

/** Where a attestation reservation is in its life cycle. */
public enum AttestationReservationStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    AttestationReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
