package com.acme.finance.regreport.submission.threshold;

/** One step of the tiered submission threshold calculation. */
public interface TieredSubmissionThresholdModifier {
    String describe();

    double adjust(TieredSubmissionThreshold item, double value);
}
