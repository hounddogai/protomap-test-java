package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedPeriodCloseClaimWorkflows {
    private BatchedPeriodCloseClaimWorkflows() {}

    public static BatchedPeriodCloseClaimCoordinator newBatchedPeriodCloseClaimCoordinator(BatchedPeriodCloseClaimStore store, Clock clock, Registry flags) {
        return new BatchedPeriodCloseClaimCoordinator(
                store,
                BatchedPeriodCloseClaimRules.defaultBatchedPeriodCloseClaimValidator(),
                clock,
                new ArrayList<>(),
                BatchedPeriodCloseClaimEngines.defaultBatchedPeriodCloseClaimEngine(flags));
    }
}
