package com.acme.finance.credit.covenant.covenantrecord;

/** Where a covenant adjustment is in its life cycle. */
public enum CovenantAdjustmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CovenantAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
