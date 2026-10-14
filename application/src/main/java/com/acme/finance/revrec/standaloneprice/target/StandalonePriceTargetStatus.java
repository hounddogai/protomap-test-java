package com.acme.finance.revrec.standaloneprice.target;

/** Where a standalone price target is in its life cycle. */
public enum StandalonePriceTargetStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StandalonePriceTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
