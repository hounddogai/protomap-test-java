package com.acme.finance.investor.allocation.pendingallocationadjustment;

import java.util.ArrayList;
import java.util.List;

public final class AllocationSegmentRules {
    private AllocationSegmentRules() {}

    public static AllocationSegmentValidator defaultAllocationSegmentValidator() {
        return new AllocationSegmentValidator(
                new ArrayList<>(List.of(
                        new AllocationSegmentAmountRangeRule(9.7, 2084.6),
                        new AllocationSegmentCodeLengthRule(3600),
                        new AllocationSegmentApprovedGuardRule(5.2),
                        new AllocationSegmentCodePrefixRule("Q"),
                        new AllocationSegmentUnitLengthRule(255))));
    }
}
