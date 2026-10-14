package com.acme.finance.fpna.variance.forecast;

/** One step of the variance forecast calculation. */
public interface VarianceForecastAdjuster {
    String describe();

    double adjust(VarianceForecast item, double value);
}
