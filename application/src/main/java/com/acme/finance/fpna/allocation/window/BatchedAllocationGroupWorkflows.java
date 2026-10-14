package com.acme.finance.fpna.allocation.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedAllocationGroupWorkflows {
    private BatchedAllocationGroupWorkflows() {}

    public static BatchedAllocationGroupService newBatchedAllocationGroupService(BatchedAllocationGroupStore store, Clock clock) {
        return new BatchedAllocationGroupService(
                store,
                BatchedAllocationGroupRules.defaultBatchedAllocationGroupValidator(),
                clock,
                new ArrayList<>());
    }
}
