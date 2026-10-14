package com.acme.finance.cashmgmt.forecast.estimate;

import java.util.List;

/** A rule a default forecast review must pass. Check returns its problems, or none. */
public interface DefaultForecastReviewRule {
    List<String> check(DefaultForecastReview item);
}
