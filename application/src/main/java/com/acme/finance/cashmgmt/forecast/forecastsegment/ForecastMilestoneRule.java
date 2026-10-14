package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.List;

/** A rule a forecast milestone must pass. Check returns its problems, or none. */
public interface ForecastMilestoneRule {
    List<String> check(ForecastMilestone item);
}
