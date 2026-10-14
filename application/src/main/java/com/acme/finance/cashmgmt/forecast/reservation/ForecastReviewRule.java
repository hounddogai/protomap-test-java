package com.acme.finance.cashmgmt.forecast.reservation;

import java.util.List;

/** A rule a forecast review must pass. Check returns its problems, or none. */
public interface ForecastReviewRule {
    List<String> check(ForecastReview item);
}
