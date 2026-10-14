package com.acme.finance.leasing.remeasurement.quota;

import java.util.List;

/** A rule a weighted remeasurement batch must pass. Check returns its problems, or none. */
public interface WeightedRemeasurementBatchRule {
    List<String> check(WeightedRemeasurementBatch item);
}
