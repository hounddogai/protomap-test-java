package com.acme.finance.fpna.driver.driveroverride;

/** One step of the driver variance calculation. */
public interface DriverVarianceAdjuster {
    String describe();

    double adjust(DriverVariance item, double value);
}
