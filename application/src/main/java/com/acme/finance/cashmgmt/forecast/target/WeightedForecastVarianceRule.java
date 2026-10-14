package com.acme.finance.cashmgmt.forecast.target;

import java.util.List;

/** A rule a weighted forecast variance must pass. Check returns its problems, or none. */
public interface WeightedForecastVarianceRule {
    List<String> check(WeightedForecastVariance item);
}
