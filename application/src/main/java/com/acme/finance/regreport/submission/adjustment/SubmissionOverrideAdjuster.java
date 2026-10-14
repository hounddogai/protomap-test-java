package com.acme.finance.regreport.submission.adjustment;

/** One step of the submission override calculation. */
public interface SubmissionOverrideAdjuster {
    String describe();

    double adjust(SubmissionOverride item, double value);
}
