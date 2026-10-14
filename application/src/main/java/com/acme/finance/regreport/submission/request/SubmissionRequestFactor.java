package com.acme.finance.regreport.submission.request;

/** One step of the submission request calculation. */
public interface SubmissionRequestFactor {
    String describe();

    double adjust(SubmissionRequest item, double value);
}
