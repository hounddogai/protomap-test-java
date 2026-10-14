package com.acme.finance.spendctl.policybreach.draft;

/** One step of the lenient policy breach forecast calculation. */
public interface LenientPolicyBreachForecastStep {
    String describe();

    double adjust(LenientPolicyBreachForecast item, double value);
}
