package com.acme.finance.fpna.headcountplan.draft;

import java.util.ArrayList;
import java.util.List;

public final class BatchedHeadcountPlanReviewRules {
    private BatchedHeadcountPlanReviewRules() {}

    public static BatchedHeadcountPlanReviewValidator defaultBatchedHeadcountPlanReviewValidator() {
        return new BatchedHeadcountPlanReviewValidator(
                new ArrayList<>(List.of(
                        new BatchedHeadcountPlanReviewTitleLengthRule(120),
                        new BatchedHeadcountPlanReviewCodePrefixRule("Q"),
                        new BatchedHeadcountPlanReviewRequiredTitleRule("batched headcount plan review needs this field"),
                        new BatchedHeadcountPlanReviewCapacityRangeRule(86400, 86400))));
    }
}
