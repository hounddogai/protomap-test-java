package com.acme.finance.credit.limitbreach.bundle;

public final class ScheduledLimitBreachSegments {
    private ScheduledLimitBreachSegments() {}

    /** Starts a scheduled limit breach segment in status draft. */
    public static ScheduledLimitBreachSegment newScheduledLimitBreachSegment(String code, String name) {
        return new ScheduledLimitBreachSegment(
                code,
                name,
                0,
                0,
                "",
                "",
                "",
                0,
                false,
                ScheduledLimitBreachSegmentStatus.DRAFT);
    }
}
