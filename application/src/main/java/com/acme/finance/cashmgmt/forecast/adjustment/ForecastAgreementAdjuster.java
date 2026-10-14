package com.acme.finance.cashmgmt.forecast.adjustment;

/** One step of the forecast agreement calculation. */
public interface ForecastAgreementAdjuster {
    String describe();

    double adjust(ForecastAgreement item, double value);
}
