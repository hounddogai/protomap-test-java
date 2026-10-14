package com.acme.finance.fpna.planversion.profile;

/** Where a strict plan version reservation is in its life cycle. */
public enum StrictPlanVersionReservationStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    StrictPlanVersionReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
