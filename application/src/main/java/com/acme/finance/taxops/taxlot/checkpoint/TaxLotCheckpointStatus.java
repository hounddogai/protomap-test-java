package com.acme.finance.taxops.taxlot.checkpoint;

/** Where a tax lot checkpoint is in its life cycle. */
public enum TaxLotCheckpointStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    TaxLotCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
