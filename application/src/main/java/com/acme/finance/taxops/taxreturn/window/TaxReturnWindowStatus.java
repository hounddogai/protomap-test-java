package com.acme.finance.taxops.taxreturn.window;

/** Where a tax return window is in its life cycle. */
public enum TaxReturnWindowStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TaxReturnWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
