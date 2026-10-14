package com.acme.finance.cashmgmt.forecast.agreement;

/** One step of the strict forecast draft calculation. */
public interface StrictForecastDraftAdjuster {
    String describe();

    double adjust(StrictForecastDraft item, double value);
}
