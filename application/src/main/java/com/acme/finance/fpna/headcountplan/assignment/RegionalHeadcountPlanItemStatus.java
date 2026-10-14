package com.acme.finance.fpna.headcountplan.assignment;

/** Where a regional headcount plan item is in its life cycle. */
public enum RegionalHeadcountPlanItemStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RegionalHeadcountPlanItemStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
