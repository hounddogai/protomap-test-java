package com.acme.finance.leasing.remeasurement.agreement;

/** One step of the remeasurement agreement calculation. */
public interface RemeasurementAgreementAdjuster {
    String describe();

    double adjust(RemeasurementAgreement item, double value);
}
