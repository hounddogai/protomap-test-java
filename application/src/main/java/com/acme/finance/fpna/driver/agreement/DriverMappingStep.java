package com.acme.finance.fpna.driver.agreement;

/** One step of the driver mapping calculation. */
public interface DriverMappingStep {
    String describe();

    double adjust(DriverMapping item, double value);
}
