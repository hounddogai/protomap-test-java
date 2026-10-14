package com.acme.finance.regreport.submission.window;

/** One step of the submission batch calculation. */
public interface SubmissionBatchAdjuster {
    String describe();

    double adjust(SubmissionBatch item, double value);
}
