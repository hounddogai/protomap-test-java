package com.acme.finance.taxops.taxreturn.profile;

/** Where a strict tax return override is in its life cycle. */
public enum StrictTaxReturnOverrideStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    StrictTaxReturnOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
