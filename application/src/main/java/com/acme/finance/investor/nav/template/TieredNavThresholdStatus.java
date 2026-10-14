package com.acme.finance.investor.nav.template;

/** Where a tiered nav threshold is in its life cycle. */
public enum TieredNavThresholdStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    TieredNavThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
