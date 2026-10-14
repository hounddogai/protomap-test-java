package com.acme.finance.leasing.renewal.forecast;

/** One step of the manual renewal forecast calculation. */
public interface ManualRenewalForecastAdjuster {
    String describe();

    double adjust(ManualRenewalForecast item, double value);
}
