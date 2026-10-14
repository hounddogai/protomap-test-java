package com.acme.finance.cashmgmt.forecast.forecastaudit;

/** One step of the adaptive forecast rule calculation. */
public interface AdaptiveForecastRuleStep {
    String describe();

    double adjust(AdaptiveForecastRule item, double value);
}
