package com.acme.finance.taxops.withholding.profile;

/** Where a strict withholding profile is in its life cycle. */
public enum StrictWithholdingProfileStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    StrictWithholdingProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
