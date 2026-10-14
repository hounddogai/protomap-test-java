package com.acme.finance.taxops.taxreturn.returnpolicy;

/** One step of the weighted tax return forecast calculation. */
public interface WeightedTaxReturnForecastStep {
    String describe();

    double adjust(WeightedTaxReturnForecast item, double value);
}
