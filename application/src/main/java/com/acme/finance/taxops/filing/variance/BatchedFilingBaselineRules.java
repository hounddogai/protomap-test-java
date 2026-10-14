package com.acme.finance.taxops.filing.variance;

import java.util.ArrayList;
import java.util.List;

public final class BatchedFilingBaselineRules {
    private BatchedFilingBaselineRules() {}

    public static BatchedFilingBaselineValidator defaultBatchedFilingBaselineValidator() {
        return new BatchedFilingBaselineValidator(
                new ArrayList<>(List.of(
                        new BatchedFilingBaselineCreatedAtRangeRule(16, 255),
                        new BatchedFilingBaselineRequiredCodeRule("batched filing baseline needs a value"),
                        new BatchedFilingBaselineDurationMinutesRangeRule(1000, 1000),
                        new BatchedFilingBaselineRequiredSegmentRule("batched filing baseline needs an entry"),
                        new BatchedFilingBaselineExpiresAtRangeRule(16, 64),
                        new BatchedFilingBaselineRequiredNotesRule("batched filing baseline needs this field"))));
    }
}
