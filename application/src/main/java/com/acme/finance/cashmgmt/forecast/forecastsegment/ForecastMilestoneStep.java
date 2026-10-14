package com.acme.finance.cashmgmt.forecast.forecastsegment;

/** One step of the forecast milestone calculation. */
public interface ForecastMilestoneStep {
    String describe();

    double adjust(ForecastMilestone item, double value);
}
