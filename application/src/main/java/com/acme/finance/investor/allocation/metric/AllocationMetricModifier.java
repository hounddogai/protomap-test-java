package com.acme.finance.investor.allocation.metric;

/** One step of the allocation metric calculation. */
public interface AllocationMetricModifier {
    String describe();

    double adjust(AllocationMetric item, double value);
}
