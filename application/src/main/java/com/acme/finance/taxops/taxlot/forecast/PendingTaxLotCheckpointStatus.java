package com.acme.finance.taxops.taxlot.forecast;

/** Where a pending tax lot checkpoint is in its life cycle. */
public enum PendingTaxLotCheckpointStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PendingTaxLotCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
