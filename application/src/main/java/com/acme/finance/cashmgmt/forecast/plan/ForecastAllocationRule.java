package com.acme.finance.cashmgmt.forecast.plan;

import java.util.List;

/** A rule a forecast allocation must pass. Check returns its problems, or none. */
public interface ForecastAllocationRule {
    List<String> check(ForecastAllocation item);
}
