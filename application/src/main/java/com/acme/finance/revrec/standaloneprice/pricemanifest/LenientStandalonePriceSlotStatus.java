package com.acme.finance.revrec.standaloneprice.pricemanifest;

/** Where a lenient standalone price slot is in its life cycle. */
public enum LenientStandalonePriceSlotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LenientStandalonePriceSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
