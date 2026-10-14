package com.acme.finance.cashmgmt.forecast.exception;

import java.util.List;

/** A rule a strict forecast metric must pass. Check returns its problems, or none. */
public interface StrictForecastMetricRule {
    List<String> check(StrictForecastMetric item);
}
