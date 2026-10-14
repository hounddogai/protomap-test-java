package com.acme.finance.leasing.amortization.reservation;

/** Where a amortization request is in its life cycle. */
public enum AmortizationRequestStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AmortizationRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
