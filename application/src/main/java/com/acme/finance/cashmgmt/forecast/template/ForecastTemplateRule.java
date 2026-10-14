package com.acme.finance.cashmgmt.forecast.template;

import java.util.List;

/** A rule a forecast template must pass. Check returns its problems, or none. */
public interface ForecastTemplateRule {
    List<String> check(ForecastTemplate item);
}
