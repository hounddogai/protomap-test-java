package com.acme.finance.regreport.submission.exception;

/** One step of the adaptive submission window calculation. */
public interface AdaptiveSubmissionWindowStep {
    String describe();

    double adjust(AdaptiveSubmissionWindow item, double value);
}
