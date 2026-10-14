package com.acme.finance.taxops.taxlot.batch;

/** Where a default tax lot variance is in its life cycle. */
public enum DefaultTaxLotVarianceStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DefaultTaxLotVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
