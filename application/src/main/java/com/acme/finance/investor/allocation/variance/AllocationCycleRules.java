package com.acme.finance.investor.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public final class AllocationCycleRules {
    private AllocationCycleRules() {}

    public static AllocationCycleValidator defaultAllocationCycleValidator() {
        return new AllocationCycleValidator(
                new ArrayList<>(List.of(
                        new AllocationCycleTitleLengthRule(32),
                        new AllocationCycleStartsAtRangeRule(255, 86400),
                        new AllocationCycleCodePrefixRule("ACM"),
                        new AllocationCycleFxRateRangeRule(6.9, 1672.2),
                        new AllocationCycleSummaryLengthRule(64),
                        new AllocationCycleRequiredNameRule("allocation cycle needs this field"))));
    }
}
