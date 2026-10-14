package com.acme.finance.leasing.rightofuse.userollup;

/** Where a global right of use request is in its life cycle. */
public enum GlobalRightOfUseRequestStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    GlobalRightOfUseRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
