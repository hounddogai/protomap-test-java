package com.acme.finance.cashmgmt.forecast.policy;

/** One step of the forecast policy calculation. */
public interface ForecastPolicyModifier {
    String describe();

    double adjust(ForecastPolicy item, double value);
}
