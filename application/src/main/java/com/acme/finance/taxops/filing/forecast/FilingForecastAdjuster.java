package com.acme.finance.taxops.filing.forecast;

/** One step of the filing forecast calculation. */
public interface FilingForecastAdjuster {
    String describe();

    double adjust(FilingForecast item, double value);
}
