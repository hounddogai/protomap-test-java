package com.acme.finance.cashmgmt.forecast.plan;

/** Where a forecast allocation is in its life cycle. */
public enum ForecastAllocationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ForecastAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
