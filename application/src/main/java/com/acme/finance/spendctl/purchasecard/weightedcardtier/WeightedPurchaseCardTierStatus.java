package com.acme.finance.spendctl.purchasecard.weightedcardtier;

/** Where a weighted purchase card tier is in its life cycle. */
public enum WeightedPurchaseCardTierStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    WeightedPurchaseCardTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
