package com.acme.finance.investor.fund.fundmetric;

/** Where a legacy fund metric is in its life cycle. */
public enum LegacyFundMetricStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LegacyFundMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
