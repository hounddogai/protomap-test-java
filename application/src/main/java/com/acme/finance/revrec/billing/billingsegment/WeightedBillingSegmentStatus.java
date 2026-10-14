package com.acme.finance.revrec.billing.billingsegment;

/** Where a weighted billing segment is in its life cycle. */
public enum WeightedBillingSegmentStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    WeightedBillingSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
