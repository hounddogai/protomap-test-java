package com.acme.finance.cashmgmt.forecast.bundle;

/** One step of the forecast notice calculation. */
public interface ForecastNoticeFactor {
    String describe();

    double adjust(ForecastNotice item, double value);
}
