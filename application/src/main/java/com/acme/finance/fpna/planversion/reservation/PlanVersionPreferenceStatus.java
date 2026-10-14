package com.acme.finance.fpna.planversion.reservation;

/** Where a plan version preference is in its life cycle. */
public enum PlanVersionPreferenceStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PlanVersionPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
