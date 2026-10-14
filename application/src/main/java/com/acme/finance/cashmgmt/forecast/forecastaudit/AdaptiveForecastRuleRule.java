package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.List;

/** A rule a adaptive forecast rule must pass. Check returns its problems, or none. */
public interface AdaptiveForecastRuleRule {
    List<String> check(AdaptiveForecastRule item);
}
