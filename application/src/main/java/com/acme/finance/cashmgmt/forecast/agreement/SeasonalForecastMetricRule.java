package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.List;

/** A rule a seasonal forecast metric must pass. Check returns its problems, or none. */
public interface SeasonalForecastMetricRule {
    List<String> check(SeasonalForecastMetric item);
}
