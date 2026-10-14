package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.List;

/** A rule a primary forecast review must pass. Check returns its problems, or none. */
public interface PrimaryForecastReviewRule {
    List<String> check(PrimaryForecastReview item);
}
