package com.acme.finance.taxops.withholding.bundle;

/** Where a withholding threshold is in its life cycle. */
public enum WithholdingThresholdStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    WithholdingThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
