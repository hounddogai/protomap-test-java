package com.acme.finance.revrec.billing.billingsegment;

/** Where a primary billing draft is in its life cycle. */
public enum PrimaryBillingDraftStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PrimaryBillingDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
