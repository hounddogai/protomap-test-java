package com.acme.finance.credit.collateral.forecast;

/** One step of the collateral forecast calculation. */
public interface CollateralForecastModifier {
    String describe();

    double adjust(CollateralForecast item, double value);
}
