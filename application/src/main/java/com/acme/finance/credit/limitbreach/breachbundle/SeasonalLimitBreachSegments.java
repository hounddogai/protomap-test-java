package com.acme.finance.credit.limitbreach.breachbundle;

public final class SeasonalLimitBreachSegments {
    private SeasonalLimitBreachSegments() {}

    /** Starts a seasonal limit breach segment in status created. */
    public static SeasonalLimitBreachSegment newSeasonalLimitBreachSegment(String code, String label) {
        return new SeasonalLimitBreachSegment(code, label, "", 0, 0.0, "", 0, SeasonalLimitBreachSegmentStatus.CREATED);
    }
}
