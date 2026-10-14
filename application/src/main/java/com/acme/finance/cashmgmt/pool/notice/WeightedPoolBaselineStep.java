package com.acme.finance.cashmgmt.pool.notice;

/** One step of the weighted pool baseline calculation. */
public interface WeightedPoolBaselineStep {
    String describe();

    double adjust(WeightedPoolBaseline item, double value);
}
