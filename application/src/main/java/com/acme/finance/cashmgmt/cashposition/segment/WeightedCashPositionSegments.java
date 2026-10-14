package com.acme.finance.cashmgmt.cashposition.segment;

public final class WeightedCashPositionSegments {
    private WeightedCashPositionSegments() {}

    /** Starts a weighted cash position segment in status planned. */
    public static WeightedCashPositionSegment newWeightedCashPositionSegment(String code, String name) {
        return new WeightedCashPositionSegment(code, name, "", 0.0, 0, 0, WeightedCashPositionSegmentStatus.PLANNED);
    }
}
