package com.acme.finance.cashmgmt.forecast.estimate;

import java.util.List;

/** A rule a regional forecast group must pass. Check returns its problems, or none. */
public interface RegionalForecastGroupRule {
    List<String> check(RegionalForecastGroup item);
}
