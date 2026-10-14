package com.acme.finance.cashmgmt.forecast.draft;

/** One step of the forecast group calculation. */
public interface ForecastGroupAdjuster {
    String describe();

    double adjust(ForecastGroup item, double value);
}
