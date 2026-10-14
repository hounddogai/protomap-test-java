package com.acme.finance.revrec.standaloneprice.bundle;

/** Where a adaptive standalone price bundle is in its life cycle. */
public enum AdaptiveStandalonePriceBundleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AdaptiveStandalonePriceBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
