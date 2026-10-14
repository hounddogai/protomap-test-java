package com.acme.finance.credit.covenant.cycle;

/** Where a legacy covenant forecast is in its life cycle. */
public enum LegacyCovenantForecastStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LegacyCovenantForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
