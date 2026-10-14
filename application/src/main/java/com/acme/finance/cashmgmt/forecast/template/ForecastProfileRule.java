package com.acme.finance.cashmgmt.forecast.template;

import java.util.List;

/** A rule a forecast profile must pass. Check returns its problems, or none. */
public interface ForecastProfileRule {
    List<String> check(ForecastProfile item);
}
