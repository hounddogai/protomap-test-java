package com.acme.finance.leasing.renewal.entry;

/** One step of the renewal forecast calculation. */
public interface RenewalForecastFactor {
    String describe();

    double adjust(RenewalForecast item, double value);
}
