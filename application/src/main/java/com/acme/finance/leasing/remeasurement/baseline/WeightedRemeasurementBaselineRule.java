package com.acme.finance.leasing.remeasurement.baseline;

import java.util.List;

/** A rule a weighted remeasurement baseline must pass. Check returns its problems, or none. */
public interface WeightedRemeasurementBaselineRule {
    List<String> check(WeightedRemeasurementBaseline item);
}
