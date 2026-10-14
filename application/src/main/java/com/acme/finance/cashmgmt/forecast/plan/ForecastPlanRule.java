package com.acme.finance.cashmgmt.forecast.plan;

import java.util.List;

/** A rule a forecast plan must pass. Check returns its problems, or none. */
public interface ForecastPlanRule {
    List<String> check(ForecastPlan item);
}
