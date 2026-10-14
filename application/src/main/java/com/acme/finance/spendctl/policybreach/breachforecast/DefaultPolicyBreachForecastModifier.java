package com.acme.finance.spendctl.policybreach.breachforecast;

/** One step of the default policy breach forecast calculation. */
public interface DefaultPolicyBreachForecastModifier {
    String describe();

    double adjust(DefaultPolicyBreachForecast item, double value);
}
