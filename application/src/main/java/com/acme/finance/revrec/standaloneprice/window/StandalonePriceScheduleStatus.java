package com.acme.finance.revrec.standaloneprice.window;

/** Where a standalone price schedule is in its life cycle. */
public enum StandalonePriceScheduleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StandalonePriceScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
