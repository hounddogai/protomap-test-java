package com.acme.finance.credit.limitbreach.agreement;

/** Where a limit breach checkpoint is in its life cycle. */
public enum LimitBreachCheckpointStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LimitBreachCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
