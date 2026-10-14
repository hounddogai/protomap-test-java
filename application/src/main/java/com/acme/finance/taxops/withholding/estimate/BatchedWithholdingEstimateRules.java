package com.acme.finance.taxops.withholding.estimate;

import java.util.ArrayList;
import java.util.List;

public final class BatchedWithholdingEstimateRules {
    private BatchedWithholdingEstimateRules() {}

    public static BatchedWithholdingEstimateValidator defaultBatchedWithholdingEstimateValidator() {
        return new BatchedWithholdingEstimateValidator(
                new ArrayList<>(List.of(
                        new BatchedWithholdingEstimateCapacityRangeRule(16, 16),
                        new BatchedWithholdingEstimateUpdatedAtRangeRule(64, 64),
                        new BatchedWithholdingEstimateRequiredChecksumRule("batched withholding estimate needs a value"),
                        new BatchedWithholdingEstimateExposureRangeRule(2.9, 4720.6),
                        new BatchedWithholdingEstimateRequiredCodeRule("batched withholding estimate needs an entry"))));
    }
}
