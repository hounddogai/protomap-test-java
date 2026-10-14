package com.acme.finance.taxops.withholding.withholdingbundle;

/** Where a withholding profile is in its life cycle. */
public enum WithholdingProfileStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    WithholdingProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
