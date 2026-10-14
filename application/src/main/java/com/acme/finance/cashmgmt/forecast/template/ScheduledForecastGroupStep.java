package com.acme.finance.cashmgmt.forecast.template;

/** One step of the scheduled forecast group calculation. */
public interface ScheduledForecastGroupStep {
    String describe();

    double adjust(ScheduledForecastGroup item, double value);
}
