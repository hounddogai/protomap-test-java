package com.acme.finance.cashmgmt.forecast.threshold;

import java.util.List;

/** A rule a forecast threshold must pass. Check returns its problems, or none. */
public interface ForecastThresholdRule {
    List<String> check(ForecastThreshold item);
}
