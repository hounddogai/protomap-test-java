package com.acme.finance.revrec.contract.assignment;

/** Where a adaptive contract reservation is in its life cycle. */
public enum AdaptiveContractReservationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AdaptiveContractReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
