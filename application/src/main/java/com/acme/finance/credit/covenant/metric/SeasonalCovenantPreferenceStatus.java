package com.acme.finance.credit.covenant.metric;

/** Where a seasonal covenant preference is in its life cycle. */
public enum SeasonalCovenantPreferenceStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    SeasonalCovenantPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
