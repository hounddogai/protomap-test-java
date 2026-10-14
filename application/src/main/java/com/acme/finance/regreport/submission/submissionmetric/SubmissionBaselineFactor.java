package com.acme.finance.regreport.submission.submissionmetric;

/** One step of the submission baseline calculation. */
public interface SubmissionBaselineFactor {
    String describe();

    double adjust(SubmissionBaseline item, double value);
}
