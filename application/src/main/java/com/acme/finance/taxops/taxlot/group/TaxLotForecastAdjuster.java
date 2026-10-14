package com.acme.finance.taxops.taxlot.group;

/** One step of the tax lot forecast calculation. */
public interface TaxLotForecastAdjuster {
    String describe();

    double adjust(TaxLotForecast item, double value);
}
