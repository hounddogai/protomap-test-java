package com.acme.finance.fpna.headcountplan.batch;

/** One step of the adaptive headcount plan batch calculation. */
public interface AdaptiveHeadcountPlanBatchStep {
    String describe();

    double adjust(AdaptiveHeadcountPlanBatch item, double value);
}
