package com.acme.finance.regreport.submission.cycle;

/** One step of the global submission cycle calculation. */
public interface GlobalSubmissionCycleModifier {
    String describe();

    double adjust(GlobalSubmissionCycle item, double value);
}
