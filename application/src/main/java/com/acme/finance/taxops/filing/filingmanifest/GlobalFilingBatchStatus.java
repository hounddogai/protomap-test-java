package com.acme.finance.taxops.filing.filingmanifest;

/** Where a global filing batch is in its life cycle. */
public enum GlobalFilingBatchStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    GlobalFilingBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
