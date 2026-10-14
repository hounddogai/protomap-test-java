package com.acme.finance.fpna.planversion.adjustment;

/** Where a legacy plan version notice is in its life cycle. */
public enum LegacyPlanVersionNoticeStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    LegacyPlanVersionNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
