package com.acme.finance.cashmgmt.pool.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedPoolSlotWorkflows {
    private BatchedPoolSlotWorkflows() {}

    public static BatchedPoolSlotWorkflow newBatchedPoolSlotWorkflow(BatchedPoolSlotStore store, Clock clock) {
        return new BatchedPoolSlotWorkflow(
                store,
                BatchedPoolSlotRules.defaultBatchedPoolSlotValidator(),
                clock,
                new ArrayList<>(),
                BatchedPoolSlotEngines.defaultBatchedPoolSlotEngine());
    }
}
