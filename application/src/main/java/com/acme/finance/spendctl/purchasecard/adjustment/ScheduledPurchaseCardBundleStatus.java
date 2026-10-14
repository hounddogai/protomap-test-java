package com.acme.finance.spendctl.purchasecard.adjustment;

/** Where a scheduled purchase card bundle is in its life cycle. */
public enum ScheduledPurchaseCardBundleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ScheduledPurchaseCardBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
