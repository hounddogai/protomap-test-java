package com.acme.finance.investor.allocation.cycle;

import java.util.ArrayList;
import java.util.List;

public final class AllocationBatchRules {
    private AllocationBatchRules() {}

    public static AllocationBatchValidator defaultAllocationBatchValidator() {
        return new AllocationBatchValidator(
                new ArrayList<>(List.of(
                        new AllocationBatchCountryLengthRule(64),
                        new AllocationBatchSequenceRangeRule(120, 86400),
                        new AllocationBatchRequiredCodeRule("allocation batch needs this field"),
                        new AllocationBatchRequiredNameRule("allocation batch needs this field"))));
    }
}
