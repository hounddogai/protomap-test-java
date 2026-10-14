package com.acme.finance.spendctl.purchasecard.budget;

/** Where a purchase card manifest is in its life cycle. */
public enum PurchaseCardManifestStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PurchaseCardManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
