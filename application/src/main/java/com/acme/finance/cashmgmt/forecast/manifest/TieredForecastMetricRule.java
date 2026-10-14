package com.acme.finance.cashmgmt.forecast.manifest;

import java.util.List;

/** A rule a tiered forecast metric must pass. Check returns its problems, or none. */
public interface TieredForecastMetricRule {
    List<String> check(TieredForecastMetric item);
}
