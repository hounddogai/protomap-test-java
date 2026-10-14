package com.acme.finance.leasing.remeasurement.score;

/** One step of the lenient remeasurement forecast calculation. */
public interface LenientRemeasurementForecastStep {
    String describe();

    double adjust(LenientRemeasurementForecast item, double value);
}
