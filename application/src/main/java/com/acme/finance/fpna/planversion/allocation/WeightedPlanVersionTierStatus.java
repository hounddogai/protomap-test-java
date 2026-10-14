package com.acme.finance.fpna.planversion.allocation;

/** Where a weighted plan version tier is in its life cycle. */
public enum WeightedPlanVersionTierStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    WeightedPlanVersionTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
