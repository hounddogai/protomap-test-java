package com.acme.finance.fpna.driver.agreement;

/** One step of the driver claim calculation. */
public interface DriverClaimAdjuster {
    String describe();

    double adjust(DriverClaim item, double value);
}
