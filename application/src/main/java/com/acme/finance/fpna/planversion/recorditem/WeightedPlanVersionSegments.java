package com.acme.finance.fpna.planversion.recorditem;

public final class WeightedPlanVersionSegments {
    private WeightedPlanVersionSegments() {}

    /** Starts a weighted plan version segment in status planned. */
    public static WeightedPlanVersionSegment newWeightedPlanVersionSegment(String code, String name) {
        return new WeightedPlanVersionSegment(
                code,
                name,
                0,
                0.0,
                false,
                0.0,
                0,
                WeightedPlanVersionSegmentStatus.PLANNED);
    }
}
