package com.acme.finance.closeops.accrual.notice;

/** Where a accrual notice is in its life cycle. */
public enum AccrualNoticeStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AccrualNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
