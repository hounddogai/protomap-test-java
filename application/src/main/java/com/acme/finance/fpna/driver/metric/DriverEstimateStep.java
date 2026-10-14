package com.acme.finance.fpna.driver.metric;

/** One step of the driver estimate calculation. */
public interface DriverEstimateStep {
    String describe();

    double adjust(DriverEstimate item, double value);
}
