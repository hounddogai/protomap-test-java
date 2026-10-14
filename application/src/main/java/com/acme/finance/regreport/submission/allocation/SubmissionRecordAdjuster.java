package com.acme.finance.regreport.submission.allocation;

/** One step of the submission record calculation. */
public interface SubmissionRecordAdjuster {
    String describe();

    double adjust(SubmissionRecord item, double value);
}
