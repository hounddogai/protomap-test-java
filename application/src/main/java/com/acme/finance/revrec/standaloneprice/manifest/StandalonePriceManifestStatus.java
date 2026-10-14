package com.acme.finance.revrec.standaloneprice.manifest;

/** Where a standalone price manifest is in its life cycle. */
public enum StandalonePriceManifestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StandalonePriceManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
