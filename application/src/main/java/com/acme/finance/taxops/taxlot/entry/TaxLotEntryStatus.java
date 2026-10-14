package com.acme.finance.taxops.taxlot.entry;

/** Where a tax lot entry is in its life cycle. */
public enum TaxLotEntryStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TaxLotEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
