package com.acme.finance.credit.exposure.variance;

/** One step of the exposure forecast calculation. */
public interface ExposureForecastFactor {
    String describe();

    double adjust(ExposureForecast item, double value);
}
