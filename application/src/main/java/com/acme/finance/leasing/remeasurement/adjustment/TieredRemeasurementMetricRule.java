package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.List;

/** A rule a tiered remeasurement metric must pass. Check returns its problems, or none. */
public interface TieredRemeasurementMetricRule {
    List<String> check(TieredRemeasurementMetric item);
}
