package com.acme.finance.cashmgmt.forecast.target;

/** One step of the legacy forecast template calculation. */
public interface LegacyForecastTemplateFactor {
    String describe();

    double adjust(LegacyForecastTemplate item, double value);
}
