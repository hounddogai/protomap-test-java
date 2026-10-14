package com.acme.finance.credit.rating.exception;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedRatingBatchWorkflows {
    private BatchedRatingBatchWorkflows() {}

    public static BatchedRatingBatchCoordinator newBatchedRatingBatchCoordinator(BatchedRatingBatchStore store, Clock clock, Registry flags) {
        return new BatchedRatingBatchCoordinator(
                store,
                BatchedRatingBatchRules.defaultBatchedRatingBatchValidator(),
                clock,
                new ArrayList<>(),
                BatchedRatingBatchEngines.defaultBatchedRatingBatchEngine(flags));
    }
}
