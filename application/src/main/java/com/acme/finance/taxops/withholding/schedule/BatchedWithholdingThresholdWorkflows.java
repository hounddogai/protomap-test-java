package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedWithholdingThresholdWorkflows {
    private BatchedWithholdingThresholdWorkflows() {}

    public static BatchedWithholdingThresholdManager newBatchedWithholdingThresholdManager(BatchedWithholdingThresholdStore store, Clock clock) {
        return new BatchedWithholdingThresholdManager(
                store,
                BatchedWithholdingThresholdRules.defaultBatchedWithholdingThresholdValidator(),
                clock,
                new ArrayList<>());
    }
}
