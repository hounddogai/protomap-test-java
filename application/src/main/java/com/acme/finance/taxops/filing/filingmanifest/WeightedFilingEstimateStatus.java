package com.acme.finance.taxops.filing.filingmanifest;

/** Where a weighted filing estimate is in its life cycle. */
public enum WeightedFilingEstimateStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    WeightedFilingEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
