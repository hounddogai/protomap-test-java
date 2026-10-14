package com.acme.finance.regreport.submission.request;

/** One step of the fallback submission batch calculation. */
public interface FallbackSubmissionBatchFactor {
    String describe();

    double adjust(FallbackSubmissionBatch item, double value);
}
