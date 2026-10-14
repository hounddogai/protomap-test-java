package com.acme.finance.cashmgmt.cashposition.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedCashPositionAllocationWorkflows {
    private BatchedCashPositionAllocationWorkflows() {}

    public static BatchedCashPositionAllocationDesk newBatchedCashPositionAllocationDesk(BatchedCashPositionAllocationStore store, Clock clock) {
        return new BatchedCashPositionAllocationDesk(
                store,
                BatchedCashPositionAllocationRules.defaultBatchedCashPositionAllocationValidator(),
                clock,
                new ArrayList<>());
    }
}
