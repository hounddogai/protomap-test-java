package com.acme.finance.regreport.validation.claim;

import java.util.ArrayList;
import java.util.List;

public final class FallbackValidationSnapshotRules {
    private FallbackValidationSnapshotRules() {}

    public static FallbackValidationSnapshotValidator defaultFallbackValidationSnapshotValidator() {
        return new FallbackValidationSnapshotValidator(
                new ArrayList<>(List.of(
                        new FallbackValidationSnapshotRequiredCostCenterRule("fallback validation snapshot needs this field"),
                        new FallbackValidationSnapshotAmountRangeRule(4.9, 2472.6),
                        new FallbackValidationSnapshotValueDateRangeRule(80, 3600),
                        new FallbackValidationSnapshotBatchSizeRangeRule(32, 64),
                        new FallbackValidationSnapshotRequiredCodeRule("fallback validation snapshot needs a value"))));
    }
}
