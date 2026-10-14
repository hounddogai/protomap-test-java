package com.acme.finance.regreport.submission.draft;

/** One step of the weighted submission cycle calculation. */
public interface WeightedSubmissionCycleModifier {
    String describe();

    double adjust(WeightedSubmissionCycle item, double value);
}
