package com.acme.finance.fpna.planversion.reservation;

/** Where a plan version claim is in its life cycle. */
public enum PlanVersionClaimStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PlanVersionClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
