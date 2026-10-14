package com.acme.finance.fpna.headcountplan.preference;

/** One step of the headcount plan batch calculation. */
public interface HeadcountPlanBatchAdjuster {
    String describe();

    double adjust(HeadcountPlanBatch item, double value);
}
