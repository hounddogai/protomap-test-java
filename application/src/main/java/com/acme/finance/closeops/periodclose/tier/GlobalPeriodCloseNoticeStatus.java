package com.acme.finance.closeops.periodclose.tier;

/** Where a global period close notice is in its life cycle. */
public enum GlobalPeriodCloseNoticeStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    GlobalPeriodCloseNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
