package com.acme.finance.taxops.taxlot.checkpoint;

/** Where a tax lot mapping is in its life cycle. */
public enum TaxLotMappingStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    TaxLotMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
