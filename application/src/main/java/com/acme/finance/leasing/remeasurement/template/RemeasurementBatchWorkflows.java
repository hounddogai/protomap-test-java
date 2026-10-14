package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RemeasurementBatchWorkflows {
    private RemeasurementBatchWorkflows() {}

    public static RemeasurementBatchWorkflow newRemeasurementBatchWorkflow(RemeasurementBatchStore store, Clock clock) {
        return new RemeasurementBatchWorkflow(
                store,
                RemeasurementBatchRules.defaultRemeasurementBatchValidator(),
                clock,
                new ArrayList<>(),
                RemeasurementBatchEngines.defaultRemeasurementBatchEngine());
    }
}
