package com.acme.finance.fpna.planversion.tier;

/** Where a capped plan version item is in its life cycle. */
public enum CappedPlanVersionItemStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CappedPlanVersionItemStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
