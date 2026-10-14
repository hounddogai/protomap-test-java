package com.acme.finance.fpna.headcountplan.assignment;

/** One step of the adaptive headcount plan checkpoint calculation. */
public interface AdaptiveHeadcountPlanCheckpointStep {
    String describe();

    double adjust(AdaptiveHeadcountPlanCheckpoint item, double value);
}
