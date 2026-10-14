package com.acme.finance.fpna.headcountplan.planbundle;

/** One step of the primary headcount plan checkpoint calculation. */
public interface PrimaryHeadcountPlanCheckpointStep {
    String describe();

    double adjust(PrimaryHeadcountPlanCheckpoint item, double value);
}
