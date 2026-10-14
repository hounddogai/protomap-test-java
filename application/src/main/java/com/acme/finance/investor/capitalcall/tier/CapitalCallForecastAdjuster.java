package com.acme.finance.investor.capitalcall.tier;

/** One step of the capital call forecast calculation. */
public interface CapitalCallForecastAdjuster {
    String describe();

    double adjust(CapitalCallForecast item, double value);
}
