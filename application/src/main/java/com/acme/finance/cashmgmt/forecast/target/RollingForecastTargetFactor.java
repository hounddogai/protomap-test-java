package com.acme.finance.cashmgmt.forecast.target;

/** One step of the rolling forecast target calculation. */
public interface RollingForecastTargetFactor {
    String describe();

    double adjust(RollingForecastTarget item, double value);
}
