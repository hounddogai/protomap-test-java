package com.acme.finance.regreport.submission.submissionbudget;

/** One step of the submission threshold calculation. */
public interface SubmissionThresholdStep {
    String describe();

    double adjust(SubmissionThreshold item, double value);
}
