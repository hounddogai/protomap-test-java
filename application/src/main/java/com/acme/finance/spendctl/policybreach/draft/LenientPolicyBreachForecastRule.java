package com.acme.finance.spendctl.policybreach.draft;

import java.util.List;

/** A rule a lenient policy breach forecast must pass. Check returns its problems, or none. */
public interface LenientPolicyBreachForecastRule {
    List<String> check(LenientPolicyBreachForecast item);
}
