package com.acme.finance.revrec.standaloneprice.target;

/** Where a standalone price milestone is in its life cycle. */
public enum StandalonePriceMilestoneStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StandalonePriceMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
