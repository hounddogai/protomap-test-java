package com.acme.finance.credit.limitbreach.digest;

public final class PrimaryLimitBreachSegments {
    private PrimaryLimitBreachSegments() {}

    /** Starts a primary limit breach segment in status created. */
    public static PrimaryLimitBreachSegment newPrimaryLimitBreachSegment(String code, String name) {
        return new PrimaryLimitBreachSegment(code, name, "", 0, 0, PrimaryLimitBreachSegmentStatus.CREATED);
    }
}
