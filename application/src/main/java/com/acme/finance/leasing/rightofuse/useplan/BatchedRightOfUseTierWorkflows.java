package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedRightOfUseTierWorkflows {
    private BatchedRightOfUseTierWorkflows() {}

    public static BatchedRightOfUseTierManager newBatchedRightOfUseTierManager(BatchedRightOfUseTierStore store, Clock clock) {
        return new BatchedRightOfUseTierManager(
                store,
                BatchedRightOfUseTierRules.defaultBatchedRightOfUseTierValidator(),
                clock,
                new ArrayList<>());
    }
}
