package com.acme.finance.closeops.periodclose.closeallocation;

import java.util.ArrayList;
import java.util.List;

public final class BatchedPeriodCloseBundleRules {
    private BatchedPeriodCloseBundleRules() {}

    public static BatchedPeriodCloseBundleValidator defaultBatchedPeriodCloseBundleValidator() {
        return new BatchedPeriodCloseBundleValidator(
                new ArrayList<>(List.of(
                        new BatchedPeriodCloseBundleMaximumRangeRule(7.8, 346.1),
                        new BatchedPeriodCloseBundleLabelLengthRule(255),
                        new BatchedPeriodCloseBundleTagsLimitRule(32, new ArrayList<>()),
                        new BatchedPeriodCloseBundleCostCenterLengthRule(64))));
    }
}
