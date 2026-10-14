package com.acme.finance.credit.rating.metric;

/** One step of the pending rating metric calculation. */
public interface PendingRatingMetricStep {
    String describe();

    double adjust(PendingRatingMetric item, double value);
}
