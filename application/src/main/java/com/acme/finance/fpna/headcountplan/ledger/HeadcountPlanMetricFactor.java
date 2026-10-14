package com.acme.finance.fpna.headcountplan.ledger;

/** One step of the headcount plan metric calculation. */
public interface HeadcountPlanMetricFactor {
    String describe();

    double adjust(HeadcountPlanMetric item, double value);
}
