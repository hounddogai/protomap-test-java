package com.acme.finance.taxops.taxlot.batch;

/** Where a default tax lot mapping is in its life cycle. */
public enum DefaultTaxLotMappingStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DefaultTaxLotMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
