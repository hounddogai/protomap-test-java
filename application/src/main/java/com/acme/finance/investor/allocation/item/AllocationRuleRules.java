package com.acme.finance.investor.allocation.item;

import java.util.ArrayList;
import java.util.List;

public final class AllocationRuleRules {
    private AllocationRuleRules() {}

    public static AllocationRuleValidator defaultAllocationRuleValidator() {
        return new AllocationRuleValidator(
                new ArrayList<>(List.of(
                        new AllocationRulePrincipalRangeRule(1.7, 2625.3),
                        new AllocationRuleWindowDaysRangeRule(64, 255),
                        new AllocationRuleNameLengthRule(120),
                        new AllocationRuleDurationMinutesRangeRule(64, 1000),
                        new AllocationRuleApprovalLimitRangeRule(2.4, 4650.5))));
    }
}
