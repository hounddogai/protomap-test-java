package com.acme.finance.credit.rating.batch;

/** One step of the rating metric calculation. */
public interface RatingMetricAdjuster {
    String describe();

    double adjust(RatingMetric item, double value);
}
