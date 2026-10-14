package com.acme.finance.spendctl.purchasecard.cardscore;

/** Where a tiered purchase card score is in its life cycle. */
public enum TieredPurchaseCardScoreStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TieredPurchaseCardScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
