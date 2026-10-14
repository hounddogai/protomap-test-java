package com.acme.finance.investor.allocation.proposal;

import java.util.ArrayList;
import java.util.List;

public final class AllocationProposalRules {
    private AllocationProposalRules() {}

    public static AllocationProposalValidator defaultAllocationProposalValidator() {
        return new AllocationProposalValidator(
                new ArrayList<>(List.of(
                        new AllocationProposalAllowedCostCenterRule(
                                new ArrayList<>(List.of("weighted", "regional", "fallback"))),
                        new AllocationProposalActiveGuardRule(2.0),
                        new AllocationProposalTimezoneLengthRule(80),
                        new AllocationProposalBudgetRangeRule(4.8, 3512.3))));
    }
}
