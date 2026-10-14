package com.acme.finance.fpna.planversion.reservation;

/** Where a plan version reservation is in its life cycle. */
public enum PlanVersionReservationStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PlanVersionReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
