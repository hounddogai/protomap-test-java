package com.acme.finance.leasing.amortization.template;

/** Where a amortization profile is in its life cycle. */
public enum AmortizationProfileStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AmortizationProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
