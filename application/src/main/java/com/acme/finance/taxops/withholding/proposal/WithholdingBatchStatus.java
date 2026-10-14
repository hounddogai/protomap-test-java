package com.acme.finance.taxops.withholding.proposal;

/** Where a withholding batch is in its life cycle. */
public enum WithholdingBatchStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    WithholdingBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
