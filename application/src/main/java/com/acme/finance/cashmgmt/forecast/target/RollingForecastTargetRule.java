package com.acme.finance.cashmgmt.forecast.target;

import java.util.List;

/** A rule a rolling forecast target must pass. Check returns its problems, or none. */
public interface RollingForecastTargetRule {
    List<String> check(RollingForecastTarget item);
}
