package com.acme.finance.credit.limitbreach.estimate;

/** Where a limit breach mapping is in its life cycle. */
public enum LimitBreachMappingStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LimitBreachMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
