package com.acme.finance.cashmgmt.forecast.draft;

import java.util.List;

/** A rule a forecast group must pass. Check returns its problems, or none. */
public interface ForecastGroupRule {
    List<String> check(ForecastGroup item);
}
