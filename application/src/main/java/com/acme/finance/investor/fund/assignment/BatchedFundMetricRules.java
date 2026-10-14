package com.acme.finance.investor.fund.assignment;

import java.util.ArrayList;
import java.util.List;

public final class BatchedFundMetricRules {
    private BatchedFundMetricRules() {}

    public static BatchedFundMetricValidator defaultBatchedFundMetricValidator() {
        return new BatchedFundMetricValidator(
                new ArrayList<>(List.of(
                        new BatchedFundMetricRequiredCategoryRule("batched fund metric needs this field"),
                        new BatchedFundMetricAllowedCategoryRule(new ArrayList<>(List.of("tiered", "weighted", "tiered"))),
                        new BatchedFundMetricCodeLengthRule(32),
                        new BatchedFundMetricRequiredCodeRule("batched fund metric needs an entry"),
                        new BatchedFundMetricNameLengthRule(32))));
    }
}
