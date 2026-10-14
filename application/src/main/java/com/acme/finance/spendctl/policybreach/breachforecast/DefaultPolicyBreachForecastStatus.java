package com.acme.finance.spendctl.policybreach.breachforecast;

/** Where a default policy breach forecast is in its life cycle. */
public enum DefaultPolicyBreachForecastStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    DefaultPolicyBreachForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
