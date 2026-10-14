package com.acme.finance.taxops.filing.filingforecast;

/** One step of the pending filing forecast calculation. */
public interface PendingFilingForecastModifier {
    String describe();

    double adjust(PendingFilingForecast item, double value);
}
