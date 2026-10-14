package com.acme.finance.credit.exposure.segment;

import java.util.ArrayList;
import java.util.List;

public final class BatchedExposureSegmentRules {
    private BatchedExposureSegmentRules() {}

    public static BatchedExposureSegmentValidator defaultBatchedExposureSegmentValidator() {
        return new BatchedExposureSegmentValidator(
                new ArrayList<>(List.of(
                        new BatchedExposureSegmentAllowedLedgerCodeRule(new ArrayList<>()),
                        new BatchedExposureSegmentCostCenterLengthRule(1000),
                        new BatchedExposureSegmentRequiredCodeRule("batched exposure segment needs this field"),
                        new BatchedExposureSegmentLabelLengthRule(32),
                        new BatchedExposureSegmentFxRateRangeRule(3.7, 1235.4),
                        new BatchedExposureSegmentRequiredCostCenterRule("batched exposure segment needs a value"))));
    }
}
