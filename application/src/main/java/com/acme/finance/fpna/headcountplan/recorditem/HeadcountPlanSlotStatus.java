package com.acme.finance.fpna.headcountplan.recorditem;

/** Where a headcount plan slot is in its life cycle. */
public enum HeadcountPlanSlotStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    HeadcountPlanSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
