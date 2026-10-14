package com.acme.finance.spendctl.policybreach.baseline;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachBaselineRules {
    private PolicyBreachBaselineRules() {}

    public static PolicyBreachBaselineValidator defaultPolicyBreachBaselineValidator() {
        return new PolicyBreachBaselineValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachBaselineRequiredCategoryRule("policy breach baseline needs this field"),
                        new PolicyBreachBaselineApprovalLimitRangeRule(7.6, 1022.2),
                        new PolicyBreachBaselineRatioRangeRule(8.4, 4721.3),
                        new PolicyBreachBaselineCodeLengthRule(255))));
    }
}
