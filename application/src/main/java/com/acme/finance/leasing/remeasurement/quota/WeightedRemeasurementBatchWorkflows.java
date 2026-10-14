package com.acme.finance.leasing.remeasurement.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedRemeasurementBatchWorkflows {
    private WeightedRemeasurementBatchWorkflows() {}

    public static WeightedRemeasurementBatchService newWeightedRemeasurementBatchService(WeightedRemeasurementBatchStore store, Clock clock) {
        return new WeightedRemeasurementBatchService(
                store,
                WeightedRemeasurementBatchRules.defaultWeightedRemeasurementBatchValidator(),
                clock,
                new ArrayList<>());
    }
}
