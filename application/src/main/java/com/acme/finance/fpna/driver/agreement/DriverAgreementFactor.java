package com.acme.finance.fpna.driver.agreement;

/** One step of the driver agreement calculation. */
public interface DriverAgreementFactor {
    String describe();

    double adjust(DriverAgreement item, double value);
}
