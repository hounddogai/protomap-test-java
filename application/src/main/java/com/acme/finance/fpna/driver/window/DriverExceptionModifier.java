package com.acme.finance.fpna.driver.window;

/** One step of the driver exception calculation. */
public interface DriverExceptionModifier {
    String describe();

    double adjust(DriverException item, double value);
}
