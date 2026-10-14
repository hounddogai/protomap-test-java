package com.acme.finance.spendctl.purchasecard.cardtier;

/** Where a fallback purchase card tier is in its life cycle. */
public enum FallbackPurchaseCardTierStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    FallbackPurchaseCardTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
