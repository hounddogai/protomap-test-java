package com.acme.finance.cashmgmt.pool.threshold;

/** One step of the weighted pool template calculation. */
public interface WeightedPoolTemplateAdjuster {
    String describe();

    double adjust(WeightedPoolTemplate item, double value);
}
