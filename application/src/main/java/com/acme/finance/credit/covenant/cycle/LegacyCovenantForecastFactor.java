package com.acme.finance.credit.covenant.cycle;

/** One step of the legacy covenant forecast calculation. */
public interface LegacyCovenantForecastFactor {
    String describe();

    double adjust(LegacyCovenantForecast item, double value);
}
