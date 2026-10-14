package com.acme.finance.closeops.accrual.milestone;

/** Where a legacy accrual notice is in its life cycle. */
public enum LegacyAccrualNoticeStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LegacyAccrualNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
