package com.acme.finance.taxops.taxlot.forecast;

/** One step of the fallback tax lot forecast calculation. */
public interface FallbackTaxLotForecastAdjuster {
    String describe();

    double adjust(FallbackTaxLotForecast item, double value);
}
