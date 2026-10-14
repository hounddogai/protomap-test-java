package com.acme.finance.fpna.headcountplan.template;

/** One step of the batched headcount plan preference calculation. */
public interface BatchedHeadcountPlanPreferenceFactor {
    String describe();

    double adjust(BatchedHeadcountPlanPreference item, double value);
}
