package com.acme.finance.leasing.remeasurement.baseline;

import java.util.List;

/** A rule a tiered remeasurement adjustment must pass. Check returns its problems, or none. */
public interface TieredRemeasurementAdjustmentRule {
    List<String> check(TieredRemeasurementAdjustment item);
}
