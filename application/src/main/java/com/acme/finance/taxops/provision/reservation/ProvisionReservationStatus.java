package com.acme.finance.taxops.provision.reservation;

/** Where a provision reservation is in its life cycle. */
public enum ProvisionReservationStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ProvisionReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
