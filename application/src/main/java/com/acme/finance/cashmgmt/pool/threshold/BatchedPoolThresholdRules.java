package com.acme.finance.cashmgmt.pool.threshold;

import java.util.ArrayList;
import java.util.List;

public final class BatchedPoolThresholdRules {
    private BatchedPoolThresholdRules() {}

    public static BatchedPoolThresholdValidator defaultBatchedPoolThresholdValidator() {
        return new BatchedPoolThresholdValidator(
                new ArrayList<>(List.of(
                        new BatchedPoolThresholdQuantityRangeRule(255, 255),
                        new BatchedPoolThresholdRequiredCodeRule("batched pool threshold needs a value"),
                        new BatchedPoolThresholdOwnerIdLengthRule(64),
                        new BatchedPoolThresholdAmountRangeRule(2.1, 4264.6),
                        new BatchedPoolThresholdRequiredNameRule("batched pool threshold needs this field"),
                        new BatchedPoolThresholdNameLengthRule(32))));
    }
}
