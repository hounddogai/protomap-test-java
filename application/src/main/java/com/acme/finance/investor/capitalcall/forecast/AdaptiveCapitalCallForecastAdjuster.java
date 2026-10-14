package com.acme.finance.investor.capitalcall.forecast;

/** One step of the adaptive capital call forecast calculation. */
public interface AdaptiveCapitalCallForecastAdjuster {
    String describe();

    double adjust(AdaptiveCapitalCallForecast item, double value);
}
