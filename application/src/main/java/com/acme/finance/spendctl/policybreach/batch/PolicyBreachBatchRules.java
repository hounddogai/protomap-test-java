package com.acme.finance.spendctl.policybreach.batch;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachBatchRules {
    private PolicyBreachBatchRules() {}

    public static PolicyBreachBatchValidator defaultPolicyBreachBatchValidator() {
        return new PolicyBreachBatchValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachBatchRequiredOwnerIdRule("policy breach batch needs an entry"),
                        new PolicyBreachBatchPrincipalRangeRule(7.2, 2218.2),
                        new PolicyBreachBatchApprovalLimitRangeRule(1.4, 2862.3),
                        new PolicyBreachBatchExpiresAtRangeRule(64, 120),
                        new PolicyBreachBatchNameLengthRule(32),
                        new PolicyBreachBatchAllowedNameRule(new ArrayList<>(List.of("global", "seasonal"))))));
    }
}
