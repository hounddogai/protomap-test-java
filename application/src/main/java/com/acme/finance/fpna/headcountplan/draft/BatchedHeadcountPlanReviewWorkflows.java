package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedHeadcountPlanReviewWorkflows {
    private BatchedHeadcountPlanReviewWorkflows() {}

    public static BatchedHeadcountPlanReviewWorkflow newBatchedHeadcountPlanReviewWorkflow(BatchedHeadcountPlanReviewStore store, Clock clock, Registry flags) {
        return new BatchedHeadcountPlanReviewWorkflow(
                store,
                BatchedHeadcountPlanReviewRules.defaultBatchedHeadcountPlanReviewValidator(),
                clock,
                new ArrayList<>(),
                BatchedHeadcountPlanReviewEngines.defaultBatchedHeadcountPlanReviewEngine(flags));
    }
}
