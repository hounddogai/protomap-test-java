package com.acme.finance.cashmgmt.forecast.reservation;

/** One step of the forecast review calculation. */
public interface ForecastReviewModifier {
    String describe();

    double adjust(ForecastReview item, double value);
}
