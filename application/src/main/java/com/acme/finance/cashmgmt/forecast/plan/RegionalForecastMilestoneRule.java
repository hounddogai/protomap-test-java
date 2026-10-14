package com.acme.finance.cashmgmt.forecast.plan;

import java.util.List;

/** A rule a regional forecast milestone must pass. Check returns its problems, or none. */
public interface RegionalForecastMilestoneRule {
    List<String> check(RegionalForecastMilestone item);
}
