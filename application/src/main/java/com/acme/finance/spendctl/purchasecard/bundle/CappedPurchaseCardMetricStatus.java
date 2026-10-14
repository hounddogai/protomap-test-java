package com.acme.finance.spendctl.purchasecard.bundle;

/** Where a capped purchase card metric is in its life cycle. */
public enum CappedPurchaseCardMetricStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CappedPurchaseCardMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
