package com.acme.finance.closeops.periodclose.forecast;

/** One step of the period close forecast calculation. */
public interface PeriodCloseForecastAdjuster {
    String describe();

    double adjust(PeriodCloseForecast item, double value);
}
