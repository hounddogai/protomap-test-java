package com.acme.finance.credit.rating.request;

import java.util.ArrayList;
import java.util.List;

public final class BatchedRatingAdjustmentRules {
    private BatchedRatingAdjustmentRules() {}

    public static BatchedRatingAdjustmentValidator defaultBatchedRatingAdjustmentValidator() {
        return new BatchedRatingAdjustmentValidator(
                new ArrayList<>(List.of(
                        new BatchedRatingAdjustmentAllowedCodeRule(new ArrayList<>()),
                        new BatchedRatingAdjustmentRequiredNameRule("batched rating adjustment needs this field"),
                        new BatchedRatingAdjustmentRequiredTimezoneRule("batched rating adjustment needs this field"))));
    }
}
