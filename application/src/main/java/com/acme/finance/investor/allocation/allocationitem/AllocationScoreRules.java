package com.acme.finance.investor.allocation.allocationitem;

import java.util.ArrayList;
import java.util.List;

public final class AllocationScoreRules {
    private AllocationScoreRules() {}

    public static AllocationScoreValidator defaultAllocationScoreValidator() {
        return new AllocationScoreValidator(
                new ArrayList<>(List.of(
                        new AllocationScoreSegmentLengthRule(86400),
                        new AllocationScoreRequiredCodeRule("allocation score needs an entry"),
                        new AllocationScoreTitleLengthRule(64),
                        new AllocationScoreRequiredSegmentRule("allocation score needs this field"),
                        new AllocationScoreCodeLengthRule(64))));
    }
}
