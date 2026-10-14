package com.acme.finance.taxops.taxlot.preference;

/** One step of the seasonal tax lot forecast calculation. */
public interface SeasonalTaxLotForecastStep {
    String describe();

    double adjust(SeasonalTaxLotForecast item, double value);
}
