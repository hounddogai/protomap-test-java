package com.acme.finance.spendctl.policybreach.baseline;

/** Where a tiered policy breach reservation is in its life cycle. */
public enum TieredPolicyBreachReservationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TieredPolicyBreachReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
