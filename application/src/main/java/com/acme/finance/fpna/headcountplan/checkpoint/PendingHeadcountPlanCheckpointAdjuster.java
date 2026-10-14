package com.acme.finance.fpna.headcountplan.checkpoint;

/** One step of the pending headcount plan checkpoint calculation. */
public interface PendingHeadcountPlanCheckpointAdjuster {
    String describe();

    double adjust(PendingHeadcountPlanCheckpoint item, double value);
}
