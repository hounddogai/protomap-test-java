package com.acme.finance.taxops.filing.filingforecast;

/** Where a seasonal filing estimate is in its life cycle. */
public enum SeasonalFilingEstimateStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    SeasonalFilingEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
