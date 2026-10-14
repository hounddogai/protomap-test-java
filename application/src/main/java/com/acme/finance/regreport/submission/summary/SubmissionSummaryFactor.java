package com.acme.finance.regreport.submission.summary;

/** One step of the submission summary calculation. */
public interface SubmissionSummaryFactor {
    String describe();

    double adjust(SubmissionSummary item, double value);
}
