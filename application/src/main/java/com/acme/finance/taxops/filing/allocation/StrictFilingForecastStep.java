package com.acme.finance.taxops.filing.allocation;

/** One step of the strict filing forecast calculation. */
public interface StrictFilingForecastStep {
    String describe();

    double adjust(StrictFilingForecast item, double value);
}
