package com.acme.finance.revrec.standaloneprice.bundle;

/** Where a standalone price bundle is in its life cycle. */
public enum StandalonePriceBundleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StandalonePriceBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
