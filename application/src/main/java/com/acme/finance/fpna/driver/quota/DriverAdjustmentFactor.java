package com.acme.finance.fpna.driver.quota;

/** One step of the driver adjustment calculation. */
public interface DriverAdjustmentFactor {
    String describe();

    double adjust(DriverAdjustment item, double value);
}
