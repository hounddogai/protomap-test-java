package com.acme.finance.leasing.renewal.entry;

/** Where a renewal forecast is in its life cycle. */
public enum RenewalForecastStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RenewalForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
