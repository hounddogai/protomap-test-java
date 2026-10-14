package com.acme.finance.regreport.submission.submissionmetric;

/** One step of the submission forecast calculation. */
public interface SubmissionForecastFactor {
    String describe();

    double adjust(SubmissionForecast item, double value);
}
