package com.acme.finance.cashmgmt.forecast.template;

import java.util.List;

/** A rule a forecast override must pass. Check returns its problems, or none. */
public interface ForecastOverrideRule {
    List<String> check(ForecastOverride item);
}
