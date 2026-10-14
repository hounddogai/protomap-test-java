package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedPlanVersionSlotWorkflows {
    private BatchedPlanVersionSlotWorkflows() {}

    public static BatchedPlanVersionSlotCoordinator newBatchedPlanVersionSlotCoordinator(BatchedPlanVersionSlotStore store, Clock clock, Registry flags) {
        return new BatchedPlanVersionSlotCoordinator(
                store,
                BatchedPlanVersionSlotRules.defaultBatchedPlanVersionSlotValidator(),
                clock,
                new ArrayList<>(),
                BatchedPlanVersionSlotEngines.defaultBatchedPlanVersionSlotEngine(flags));
    }
}
