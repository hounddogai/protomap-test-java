package com.acme.finance.credit.limitbreach.snapshot;

public final class LimitBreachSegments {
    private LimitBreachSegments() {}

    /** Starts a limit breach segment in status requested. */
    public static LimitBreachSegment newLimitBreachSegment(String code, String name) {
        return new LimitBreachSegment(code, name, 0, 0, "", LimitBreachSegmentStatus.REQUESTED);
    }
}
