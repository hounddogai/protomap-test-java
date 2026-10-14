package com.acme.finance.cashmgmt.forecast.policy;

/** One step of the forecast score calculation. */
public interface ForecastScoreFactor {
    String describe();

    double adjust(ForecastScore item, double value);
}
