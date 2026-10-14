package com.acme.finance.fpna.driver.overrideitem;

/** One step of the driver baseline calculation. */
public interface DriverBaselineFactor {
    String describe();

    double adjust(DriverBaseline item, double value);
}
