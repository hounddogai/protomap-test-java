package com.acme.finance.leasing.rightofuse.userollup;

/** Where a right of use quota is in its life cycle. */
public enum RightOfUseQuotaStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    RightOfUseQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
