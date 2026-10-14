package com.acme.finance.spendctl.purchasecard.cardscore;

/** Where a weighted purchase card allocation is in its life cycle. */
public enum WeightedPurchaseCardAllocationStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    WeightedPurchaseCardAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
