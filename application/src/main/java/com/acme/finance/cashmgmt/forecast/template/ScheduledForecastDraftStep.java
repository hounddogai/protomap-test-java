package com.acme.finance.cashmgmt.forecast.template;

/** One step of the scheduled forecast draft calculation. */
public interface ScheduledForecastDraftStep {
    String describe();

    double adjust(ScheduledForecastDraft item, double value);
}
