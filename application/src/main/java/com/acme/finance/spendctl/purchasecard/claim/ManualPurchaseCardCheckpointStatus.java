package com.acme.finance.spendctl.purchasecard.claim;

/** Where a manual purchase card checkpoint is in its life cycle. */
public enum ManualPurchaseCardCheckpointStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ManualPurchaseCardCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
