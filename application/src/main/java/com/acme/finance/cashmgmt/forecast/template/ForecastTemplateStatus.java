package com.acme.finance.cashmgmt.forecast.template;

/** Where a forecast template is in its life cycle. */
public enum ForecastTemplateStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ForecastTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
