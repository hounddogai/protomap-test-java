package com.acme.finance.regreport.submission.submissionadjustment;

/** One step of the submission checkpoint calculation. */
public interface SubmissionCheckpointFactor {
    String describe();

    double adjust(SubmissionCheckpoint item, double value);
}
