package com.acme.finance.credit.limitbreach.agreement;

/** Where a limit breach adjustment is in its life cycle. */
public enum LimitBreachAdjustmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LimitBreachAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
