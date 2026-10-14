package com.acme.finance.fpna.driver.window;

/** One step of the strict driver window calculation. */
public interface StrictDriverWindowFactor {
    String describe();

    double adjust(StrictDriverWindow item, double value);
}
