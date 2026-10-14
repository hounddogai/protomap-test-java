package com.acme.finance.cashmgmt.forecast.agreement;

/** One step of the primary forecast agreement calculation. */
public interface PrimaryForecastAgreementStep {
    String describe();

    double adjust(PrimaryForecastAgreement item, double value);
}
