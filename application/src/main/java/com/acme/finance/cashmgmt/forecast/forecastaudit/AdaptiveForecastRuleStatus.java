package com.acme.finance.cashmgmt.forecast.forecastaudit;

/** Where a adaptive forecast rule is in its life cycle. */
public enum AdaptiveForecastRuleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AdaptiveForecastRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
