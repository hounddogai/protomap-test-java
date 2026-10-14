package com.acme.finance.fpna.headcountplan.baseline;

/** Where a headcount plan item is in its life cycle. */
public enum HeadcountPlanItemStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    HeadcountPlanItemStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
