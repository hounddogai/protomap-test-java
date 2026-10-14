package com.acme.finance.taxops.nexus.adjustment;

/** Where a seasonal nexus cycle is in its life cycle. */
public enum SeasonalNexusCycleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    SeasonalNexusCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
