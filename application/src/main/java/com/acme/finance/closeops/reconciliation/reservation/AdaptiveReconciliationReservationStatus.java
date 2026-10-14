package com.acme.finance.closeops.reconciliation.reservation;

/** Where a adaptive reconciliation reservation is in its life cycle. */
public enum AdaptiveReconciliationReservationStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AdaptiveReconciliationReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
