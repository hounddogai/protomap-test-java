package com.acme.finance.cashmgmt.forecast.reservation;

import java.util.List;

/** A rule a forecast target must pass. Check returns its problems, or none. */
public interface ForecastTargetRule {
    List<String> check(ForecastTarget item);
}
