package com.acme.finance.regreport.submission.summary;

/** One step of the fallback submission override calculation. */
public interface FallbackSubmissionOverrideStep {
    String describe();

    double adjust(FallbackSubmissionOverride item, double value);
}
