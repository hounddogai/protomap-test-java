package com.acme.finance.taxops.taxreturn.template;

/** Where a tax return reservation is in its life cycle. */
public enum TaxReturnReservationStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TaxReturnReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
