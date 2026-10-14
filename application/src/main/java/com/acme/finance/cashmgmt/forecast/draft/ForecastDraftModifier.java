package com.acme.finance.cashmgmt.forecast.draft;

/** One step of the forecast draft calculation. */
public interface ForecastDraftModifier {
    String describe();

    double adjust(ForecastDraft item, double value);
}
