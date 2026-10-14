package com.acme.finance.fpna.driver.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedDriverProposalWorkflows {
    private BatchedDriverProposalWorkflows() {}

    public static BatchedDriverProposalCoordinator newBatchedDriverProposalCoordinator(BatchedDriverProposalStore store, Clock clock) {
        return new BatchedDriverProposalCoordinator(
                store,
                BatchedDriverProposalRules.defaultBatchedDriverProposalValidator(),
                clock,
                new ArrayList<>(),
                BatchedDriverProposalEngines.defaultBatchedDriverProposalEngine());
    }
}
