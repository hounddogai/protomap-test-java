package com.acme.finance.cashmgmt.forecast.summary;

/** One step of the forecast summary calculation. */
public interface ForecastSummaryStep {
    String describe();

    double adjust(ForecastSummary item, double value);
}
