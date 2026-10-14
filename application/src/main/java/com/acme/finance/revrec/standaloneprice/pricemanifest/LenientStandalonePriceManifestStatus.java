package com.acme.finance.revrec.standaloneprice.pricemanifest;

/** Where a lenient standalone price manifest is in its life cycle. */
public enum LenientStandalonePriceManifestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LenientStandalonePriceManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
