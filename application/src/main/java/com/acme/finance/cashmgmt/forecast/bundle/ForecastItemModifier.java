package com.acme.finance.cashmgmt.forecast.bundle;

/** One step of the forecast item calculation. */
public interface ForecastItemModifier {
    String describe();

    double adjust(ForecastItem item, double value);
}
