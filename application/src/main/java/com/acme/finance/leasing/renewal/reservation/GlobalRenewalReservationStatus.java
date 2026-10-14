package com.acme.finance.leasing.renewal.reservation;

/** Where a global renewal reservation is in its life cycle. */
public enum GlobalRenewalReservationStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    GlobalRenewalReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
