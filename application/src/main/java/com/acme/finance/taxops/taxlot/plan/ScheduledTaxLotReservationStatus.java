package com.acme.finance.taxops.taxlot.plan;

/** Where a scheduled tax lot reservation is in its life cycle. */
public enum ScheduledTaxLotReservationStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ScheduledTaxLotReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
