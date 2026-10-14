package com.acme.finance.cashmgmt.forecast.exception;

import java.util.List;

/** A rule a rolling forecast cycle must pass. Check returns its problems, or none. */
public interface RollingForecastCycleRule {
    List<String> check(RollingForecastCycle item);
}
