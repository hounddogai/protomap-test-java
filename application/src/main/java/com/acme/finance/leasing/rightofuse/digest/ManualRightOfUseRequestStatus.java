package com.acme.finance.leasing.rightofuse.digest;

/** Where a manual right of use request is in its life cycle. */
public enum ManualRightOfUseRequestStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ManualRightOfUseRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
