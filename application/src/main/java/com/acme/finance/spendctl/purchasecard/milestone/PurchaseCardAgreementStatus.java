package com.acme.finance.spendctl.purchasecard.milestone;

/** Where a purchase card agreement is in its life cycle. */
public enum PurchaseCardAgreementStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PurchaseCardAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
