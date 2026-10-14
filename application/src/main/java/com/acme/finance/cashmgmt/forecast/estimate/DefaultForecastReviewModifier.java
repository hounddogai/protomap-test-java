package com.acme.finance.cashmgmt.forecast.estimate;

/** One step of the default forecast review calculation. */
public interface DefaultForecastReviewModifier {
    String describe();

    double adjust(DefaultForecastReview item, double value);
}
