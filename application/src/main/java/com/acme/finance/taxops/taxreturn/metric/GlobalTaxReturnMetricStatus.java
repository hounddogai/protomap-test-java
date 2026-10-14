package com.acme.finance.taxops.taxreturn.metric;

/** Where a global tax return metric is in its life cycle. */
public enum GlobalTaxReturnMetricStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    GlobalTaxReturnMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
