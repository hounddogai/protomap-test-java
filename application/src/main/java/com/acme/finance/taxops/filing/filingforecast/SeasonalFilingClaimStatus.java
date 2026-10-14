package com.acme.finance.taxops.filing.filingforecast;

/** Where a seasonal filing claim is in its life cycle. */
public enum SeasonalFilingClaimStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    SeasonalFilingClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
