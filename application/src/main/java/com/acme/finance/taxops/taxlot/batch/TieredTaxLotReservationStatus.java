package com.acme.finance.taxops.taxlot.batch;

/** Where a tiered tax lot reservation is in its life cycle. */
public enum TieredTaxLotReservationStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    TieredTaxLotReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
