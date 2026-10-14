package com.acme.finance.fpna.planversion.recorditem;

/** One step of the weighted plan version segment calculation. */
public interface WeightedPlanVersionSegmentFactor {
    String describe();

    double adjust(WeightedPlanVersionSegment item, double value);
}
