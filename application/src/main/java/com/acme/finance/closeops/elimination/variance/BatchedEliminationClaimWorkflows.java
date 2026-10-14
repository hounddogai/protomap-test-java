package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedEliminationClaimWorkflows {
    private BatchedEliminationClaimWorkflows() {}

    public static BatchedEliminationClaimManager newBatchedEliminationClaimManager(BatchedEliminationClaimStore store, Clock clock, Registry flags) {
        return new BatchedEliminationClaimManager(
                store,
                BatchedEliminationClaimRules.defaultBatchedEliminationClaimValidator(),
                clock,
                new ArrayList<>(),
                BatchedEliminationClaimEngines.defaultBatchedEliminationClaimEngine(flags));
    }
}
