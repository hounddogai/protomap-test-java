package com.acme.finance.fpna.driver.driverrule;

/** One step of the driver digest calculation. */
public interface DriverDigestModifier {
    String describe();

    double adjust(DriverDigest item, double value);
}
