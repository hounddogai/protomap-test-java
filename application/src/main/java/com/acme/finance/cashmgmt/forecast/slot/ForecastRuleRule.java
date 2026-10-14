package com.acme.finance.cashmgmt.forecast.slot;

import java.util.List;

/** A rule a forecast rule must pass. Check returns its problems, or none. */
public interface ForecastRuleRule {
    List<String> check(ForecastRule item);
}
