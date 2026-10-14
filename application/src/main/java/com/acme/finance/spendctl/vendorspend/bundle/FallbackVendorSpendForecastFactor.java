package com.acme.finance.spendctl.vendorspend.bundle;

/** One step of the fallback vendor spend forecast calculation. */
public interface FallbackVendorSpendForecastFactor {
    String describe();

    double adjust(FallbackVendorSpendForecast item, double value);
}
