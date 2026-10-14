package com.acme.finance.taxops.withholding.estimate;

/** Where a scheduled withholding notice is in its life cycle. */
public enum ScheduledWithholdingNoticeStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ScheduledWithholdingNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
