package com.acme.finance.fpna.driver.cycle;

/** One step of the driver cycle calculation. */
public interface DriverCycleAdjuster {
    String describe();

    double adjust(DriverCycle item, double value);
}
