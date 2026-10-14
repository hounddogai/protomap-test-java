package com.acme.finance.fpna.variance.forecast;

/** Where a variance reservation is in its life cycle. */
public enum VarianceReservationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    VarianceReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
