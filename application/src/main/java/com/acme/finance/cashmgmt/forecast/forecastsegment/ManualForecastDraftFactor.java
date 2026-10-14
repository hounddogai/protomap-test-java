package com.acme.finance.cashmgmt.forecast.forecastsegment;

/** One step of the manual forecast draft calculation. */
public interface ManualForecastDraftFactor {
    String describe();

    double adjust(ManualForecastDraft item, double value);
}
