package com.acme.finance.fpna.driver.driveroverride;

/** One step of the driver window calculation. */
public interface DriverWindowStep {
    String describe();

    double adjust(DriverWindow item, double value);
}
