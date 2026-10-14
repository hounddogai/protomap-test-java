package com.acme.finance.spendctl.purchasecard.cardmilestone;

/** Where a adaptive purchase card bundle is in its life cycle. */
public enum AdaptivePurchaseCardBundleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AdaptivePurchaseCardBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
