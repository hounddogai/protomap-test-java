package com.acme.finance.regreport.filing.ledger;

/** Where a manual filing metric is in its life cycle. */
public enum ManualFilingMetricStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ManualFilingMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
