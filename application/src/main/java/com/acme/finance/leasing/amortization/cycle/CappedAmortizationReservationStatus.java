package com.acme.finance.leasing.amortization.cycle;

/** Where a capped amortization reservation is in its life cycle. */
public enum CappedAmortizationReservationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CappedAmortizationReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
