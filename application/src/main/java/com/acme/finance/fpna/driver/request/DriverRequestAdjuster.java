package com.acme.finance.fpna.driver.request;

/** One step of the driver request calculation. */
public interface DriverRequestAdjuster {
    String describe();

    double adjust(DriverRequest item, double value);
}
