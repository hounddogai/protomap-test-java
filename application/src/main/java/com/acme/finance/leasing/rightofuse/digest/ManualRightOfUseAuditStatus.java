package com.acme.finance.leasing.rightofuse.digest;

/** Where a manual right of use audit is in its life cycle. */
public enum ManualRightOfUseAuditStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ManualRightOfUseAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
