package com.acme.finance.regreport.submission.profile;

/** One step of the seasonal submission batch calculation. */
public interface SeasonalSubmissionBatchAdjuster {
    String describe();

    double adjust(SeasonalSubmissionBatch item, double value);
}
