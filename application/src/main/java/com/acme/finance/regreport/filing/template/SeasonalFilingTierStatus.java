package com.acme.finance.regreport.filing.template;

/** Where a seasonal filing tier is in its life cycle. */
public enum SeasonalFilingTierStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    SeasonalFilingTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
