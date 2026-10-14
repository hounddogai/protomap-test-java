package com.acme.finance.fpna.headcountplan.metric;

/** One step of the pending headcount plan metric calculation. */
public interface PendingHeadcountPlanMetricFactor {
    String describe();

    double adjust(PendingHeadcountPlanMetric item, double value);
}
