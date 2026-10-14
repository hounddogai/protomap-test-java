package com.acme.finance.fpna.driver.driveragreement;

/** One step of the capped driver agreement calculation. */
public interface CappedDriverAgreementAdjuster {
    String describe();

    double adjust(CappedDriverAgreement item, double value);
}
