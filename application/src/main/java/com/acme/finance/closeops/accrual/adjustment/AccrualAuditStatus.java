package com.acme.finance.closeops.accrual.adjustment;

/** Where a accrual audit is in its life cycle. */
public enum AccrualAuditStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    AccrualAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
