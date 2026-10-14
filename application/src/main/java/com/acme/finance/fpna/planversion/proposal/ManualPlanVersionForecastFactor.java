package com.acme.finance.fpna.planversion.proposal;

/** One step of the manual plan version forecast calculation. */
public interface ManualPlanVersionForecastFactor {
    String describe();

    double adjust(ManualPlanVersionForecast item, double value);
}
