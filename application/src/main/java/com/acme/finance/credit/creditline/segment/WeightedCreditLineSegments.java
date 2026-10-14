package com.acme.finance.credit.creditline.segment;

public final class WeightedCreditLineSegments {
    private WeightedCreditLineSegments() {}

    /** Starts a weighted credit line segment in status new. */
    public static WeightedCreditLineSegment newWeightedCreditLineSegment(String code, String title) {
        return new WeightedCreditLineSegment(
                code,
                title,
                0.0,
                0,
                "",
                0.0,
                0,
                "",
                "",
                WeightedCreditLineSegmentStatus.NEW);
    }
}
