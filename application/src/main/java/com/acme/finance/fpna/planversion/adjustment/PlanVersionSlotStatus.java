package com.acme.finance.fpna.planversion.adjustment;

/** Where a plan version slot is in its life cycle. */
public enum PlanVersionSlotStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PlanVersionSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
