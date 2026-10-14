package com.acme.finance.revrec.billing.quota;

/** Where a weighted billing quota is in its life cycle. */
public enum WeightedBillingQuotaStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    WeightedBillingQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
