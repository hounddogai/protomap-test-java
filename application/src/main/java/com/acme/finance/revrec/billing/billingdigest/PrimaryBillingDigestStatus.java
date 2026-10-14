package com.acme.finance.revrec.billing.billingdigest;

/** Where a primary billing digest is in its life cycle. */
public enum PrimaryBillingDigestStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PrimaryBillingDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
