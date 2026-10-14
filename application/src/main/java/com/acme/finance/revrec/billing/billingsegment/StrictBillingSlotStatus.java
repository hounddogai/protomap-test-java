package com.acme.finance.revrec.billing.billingsegment;

/** Where a strict billing slot is in its life cycle. */
public enum StrictBillingSlotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StrictBillingSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
