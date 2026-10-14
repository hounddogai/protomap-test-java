package com.acme.finance.spendctl.purchasecard.review;

/** Where a seasonal purchase card review is in its life cycle. */
public enum SeasonalPurchaseCardReviewStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SeasonalPurchaseCardReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
