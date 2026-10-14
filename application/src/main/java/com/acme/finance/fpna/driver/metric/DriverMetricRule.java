package com.acme.finance.fpna.driver.metric;

import java.util.List;

/** A rule a driver metric must pass. Check returns its problems, or none. */
public interface DriverMetricRule {
    List<String> check(DriverMetric item);
}
