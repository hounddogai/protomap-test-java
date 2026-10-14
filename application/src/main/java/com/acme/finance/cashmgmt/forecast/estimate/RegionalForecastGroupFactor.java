package com.acme.finance.cashmgmt.forecast.estimate;

/** One step of the regional forecast group calculation. */
public interface RegionalForecastGroupFactor {
    String describe();

    double adjust(RegionalForecastGroup item, double value);
}
