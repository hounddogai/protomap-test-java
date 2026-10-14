package com.acme.finance.spendctl.purchasecard.cardscore;

/** Where a purchase card forecast is in its life cycle. */
public enum PurchaseCardForecastStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PurchaseCardForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
