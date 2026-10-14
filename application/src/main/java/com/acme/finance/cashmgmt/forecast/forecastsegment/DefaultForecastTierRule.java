package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.List;

/** A rule a default forecast tier must pass. Check returns its problems, or none. */
public interface DefaultForecastTierRule {
    List<String> check(DefaultForecastTier item);
}
