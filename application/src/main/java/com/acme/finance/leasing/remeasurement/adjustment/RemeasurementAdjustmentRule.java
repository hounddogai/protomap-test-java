package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.List;

/** A rule a remeasurement adjustment must pass. Check returns its problems, or none. */
public interface RemeasurementAdjustmentRule {
    List<String> check(RemeasurementAdjustment item);
}
