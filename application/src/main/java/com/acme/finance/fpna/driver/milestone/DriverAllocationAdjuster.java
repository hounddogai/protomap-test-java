package com.acme.finance.fpna.driver.milestone;

/** One step of the driver allocation calculation. */
public interface DriverAllocationAdjuster {
    String describe();

    double adjust(DriverAllocation item, double value);
}
