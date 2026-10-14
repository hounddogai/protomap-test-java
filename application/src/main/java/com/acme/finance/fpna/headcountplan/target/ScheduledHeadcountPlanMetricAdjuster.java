package com.acme.finance.fpna.headcountplan.target;

/** One step of the scheduled headcount plan metric calculation. */
public interface ScheduledHeadcountPlanMetricAdjuster {
    String describe();

    double adjust(ScheduledHeadcountPlanMetric item, double value);
}
