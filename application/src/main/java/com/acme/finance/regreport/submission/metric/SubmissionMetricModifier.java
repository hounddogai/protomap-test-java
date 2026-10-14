package com.acme.finance.regreport.submission.metric;

/** One step of the submission metric calculation. */
public interface SubmissionMetricModifier {
    String describe();

    double adjust(SubmissionMetric item, double value);
}
