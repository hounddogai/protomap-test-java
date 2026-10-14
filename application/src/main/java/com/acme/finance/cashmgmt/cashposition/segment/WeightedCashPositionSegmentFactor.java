package com.acme.finance.cashmgmt.cashposition.segment;

/** One step of the weighted cash position segment calculation. */
public interface WeightedCashPositionSegmentFactor {
    String describe();

    double adjust(WeightedCashPositionSegment item, double value);
}
