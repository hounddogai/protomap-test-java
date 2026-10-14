package com.acme.finance.spendctl.policybreach.forecast;

import java.util.List;

/** A rule a policy breach forecast must pass. Check returns its problems, or none. */
public interface PolicyBreachForecastRule {
    List<String> check(PolicyBreachForecast item);
}
