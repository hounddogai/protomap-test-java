package com.acme.finance.regreport.statutoryreturn.metric;

/** Where a statutory return metric is in its life cycle. */
public enum StatutoryReturnMetricStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StatutoryReturnMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
