package com.acme.finance.fpna.driver.forecast;

/** One step of the driver batch calculation. */
public interface DriverBatchStep {
    String describe();

    double adjust(DriverBatch item, double value);
}
