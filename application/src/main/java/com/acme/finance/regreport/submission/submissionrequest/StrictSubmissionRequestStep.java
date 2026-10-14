package com.acme.finance.regreport.submission.submissionrequest;

/** One step of the strict submission request calculation. */
public interface StrictSubmissionRequestStep {
    String describe();

    double adjust(StrictSubmissionRequest item, double value);
}
