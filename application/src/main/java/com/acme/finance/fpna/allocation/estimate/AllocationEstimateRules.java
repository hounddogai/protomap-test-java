package com.acme.finance.fpna.allocation.estimate;

import java.util.ArrayList;
import java.util.List;

public final class AllocationEstimateRules {
    private AllocationEstimateRules() {}

    public static AllocationEstimateValidator defaultAllocationEstimateValidator() {
        return new AllocationEstimateValidator(
                new ArrayList<>(List.of(
                        new AllocationEstimateAllowedCodeRule(new ArrayList<>(List.of("global", "pending"))),
                        new AllocationEstimateBatchSizeRangeRule(120, 1000),
                        new AllocationEstimateNameLengthRule(86400),
                        new AllocationEstimateRequiredNameRule("allocation estimate needs this field"),
                        new AllocationEstimateRequiredCodeRule("allocation estimate needs a value"))));
    }
}
