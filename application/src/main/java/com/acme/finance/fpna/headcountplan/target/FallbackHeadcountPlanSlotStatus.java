package com.acme.finance.fpna.headcountplan.target;

/** Where a fallback headcount plan slot is in its life cycle. */
public enum FallbackHeadcountPlanSlotStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    FallbackHeadcountPlanSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
