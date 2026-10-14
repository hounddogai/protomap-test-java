package com.acme.finance.taxops.nexus.ledger;

/** Where a seasonal nexus slot is in its life cycle. */
public enum SeasonalNexusSlotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    SeasonalNexusSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
