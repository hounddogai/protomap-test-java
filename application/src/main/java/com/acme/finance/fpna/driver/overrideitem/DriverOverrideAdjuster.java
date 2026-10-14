package com.acme.finance.fpna.driver.overrideitem;

/** One step of the driver override calculation. */
public interface DriverOverrideAdjuster {
    String describe();

    double adjust(DriverOverride item, double value);
}
