package com.acme.finance.fpna.driver.metric;

/** One step of the driver metric calculation. */
public interface DriverMetricFactor {
    String describe();

    double adjust(DriverMetric item, double value);
}
