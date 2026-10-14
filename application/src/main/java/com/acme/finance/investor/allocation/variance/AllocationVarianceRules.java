package com.acme.finance.investor.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public final class AllocationVarianceRules {
    private AllocationVarianceRules() {}

    public static AllocationVarianceValidator defaultAllocationVarianceValidator() {
        return new AllocationVarianceValidator(
                new ArrayList<>(List.of(
                        new AllocationVarianceTitleLengthRule(255),
                        new AllocationVarianceCodePrefixRule("X"),
                        new AllocationVarianceFloorValueRangeRule(2.2, 2204.9),
                        new AllocationVarianceGlAccountLengthRule(1000),
                        new AllocationVarianceRequiredTitleRule("allocation variance needs an entry"),
                        new AllocationVarianceBatchSizeRangeRule(32, 3600))));
    }
}
