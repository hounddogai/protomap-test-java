package com.acme.finance.investor.distribution.allocation;

/** Where a rolling distribution variance is in its life cycle. */
public enum RollingDistributionVarianceStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RollingDistributionVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
