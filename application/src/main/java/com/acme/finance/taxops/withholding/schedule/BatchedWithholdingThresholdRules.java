package com.acme.finance.taxops.withholding.schedule;

import java.util.ArrayList;
import java.util.List;

public final class BatchedWithholdingThresholdRules {
    private BatchedWithholdingThresholdRules() {}

    public static BatchedWithholdingThresholdValidator defaultBatchedWithholdingThresholdValidator() {
        return new BatchedWithholdingThresholdValidator(
                new ArrayList<>(List.of(
                        new BatchedWithholdingThresholdRequiredCategoryRule("batched withholding threshold needs an entry"),
                        new BatchedWithholdingThresholdGraceDaysRangeRule(32, 3600),
                        new BatchedWithholdingThresholdCodePrefixRule("REF"),
                        new BatchedWithholdingThresholdRequiredTitleRule("batched withholding threshold needs an entry"),
                        new BatchedWithholdingThresholdAllowedCodeRule(
                                new ArrayList<>(List.of("scheduled", "adaptive", "default"))))));
    }
}
