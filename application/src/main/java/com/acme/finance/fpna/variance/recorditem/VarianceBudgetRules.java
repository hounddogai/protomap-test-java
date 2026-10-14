package com.acme.finance.fpna.variance.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class VarianceBudgetRules {
    private VarianceBudgetRules() {}

    public static VarianceBudgetValidator defaultVarianceBudgetValidator() {
        return new VarianceBudgetValidator(
                new ArrayList<>(List.of(
                        new VarianceBudgetRequiredCodeRule("variance budget needs this field"),
                        new VarianceBudgetApprovalLimitRangeRule(7.8, 4898.3),
                        new VarianceBudgetRequiredTitleRule("variance budget needs a value"),
                        new VarianceBudgetThresholdRangeRule(7.3, 2609.9),
                        new VarianceBudgetTagsLimitRule(32, new ArrayList<>(List.of("strict", "primary", "strict"))))));
    }
}
