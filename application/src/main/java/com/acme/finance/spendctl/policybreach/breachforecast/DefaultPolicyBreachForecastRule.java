package com.acme.finance.spendctl.policybreach.breachforecast;

import java.util.List;

/** A rule a default policy breach forecast must pass. Check returns its problems, or none. */
public interface DefaultPolicyBreachForecastRule {
    List<String> check(DefaultPolicyBreachForecast item);
}
