package com.acme.finance.leasing.renewal.tier;

/** Where a renewal variance is in its life cycle. */
public enum RenewalVarianceStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RenewalVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
