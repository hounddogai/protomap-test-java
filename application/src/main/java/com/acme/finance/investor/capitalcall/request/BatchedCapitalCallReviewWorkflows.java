package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedCapitalCallReviewWorkflows {
    private BatchedCapitalCallReviewWorkflows() {}

    public static BatchedCapitalCallReviewManager newBatchedCapitalCallReviewManager(BatchedCapitalCallReviewStore store, Clock clock) {
        return new BatchedCapitalCallReviewManager(
                store,
                BatchedCapitalCallReviewRules.defaultBatchedCapitalCallReviewValidator(),
                clock,
                new ArrayList<>(),
                BatchedCapitalCallReviewEngines.defaultBatchedCapitalCallReviewEngine());
    }
}
