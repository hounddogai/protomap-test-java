package com.acme.finance.fpna.allocation.plan;

import java.util.ArrayList;
import java.util.List;

public final class AllocationPolicyRules {
    private AllocationPolicyRules() {}

    public static AllocationPolicyValidator defaultAllocationPolicyValidator() {
        return new AllocationPolicyValidator(
                new ArrayList<>(List.of(
                        new AllocationPolicyLabelLengthRule(64),
                        new AllocationPolicyAllowedLabelRule(new ArrayList<>()),
                        new AllocationPolicyPrincipalRangeRule(8.5, 4907.5),
                        new AllocationPolicyBudgetRangeRule(9.3, 2577.4))));
    }
}
