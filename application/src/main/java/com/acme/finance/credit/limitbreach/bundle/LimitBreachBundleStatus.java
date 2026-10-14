package com.acme.finance.credit.limitbreach.bundle;

/** Where a limit breach bundle is in its life cycle. */
public enum LimitBreachBundleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LimitBreachBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
