package com.acme.finance.revrec.standaloneprice.rule;

/** Where a standalone price slot is in its life cycle. */
public enum StandalonePriceSlotStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    StandalonePriceSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
