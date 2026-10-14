package com.acme.finance.regreport.submission.allocation;

/** One step of the submission variance calculation. */
public interface SubmissionVarianceStep {
    String describe();

    double adjust(SubmissionVariance item, double value);
}
