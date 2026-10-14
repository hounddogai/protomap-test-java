package com.acme.finance.taxops.taxreturn.plan;

/** Where a scheduled tax return request is in its life cycle. */
public enum ScheduledTaxReturnRequestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ScheduledTaxReturnRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
