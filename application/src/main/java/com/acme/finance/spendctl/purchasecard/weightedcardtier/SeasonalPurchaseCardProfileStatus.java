package com.acme.finance.spendctl.purchasecard.weightedcardtier;

/** Where a seasonal purchase card profile is in its life cycle. */
public enum SeasonalPurchaseCardProfileStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SeasonalPurchaseCardProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
