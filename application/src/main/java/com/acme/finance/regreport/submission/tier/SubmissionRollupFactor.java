package com.acme.finance.regreport.submission.tier;

/** One step of the submission rollup calculation. */
public interface SubmissionRollupFactor {
    String describe();

    double adjust(SubmissionRollup item, double value);
}
