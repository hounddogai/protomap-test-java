package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.ArrayList;
import java.util.List;

public final class ManualPolicyBreachRuleRules {
    private ManualPolicyBreachRuleRules() {}

    public static ManualPolicyBreachRuleValidator defaultManualPolicyBreachRuleValidator() {
        return new ManualPolicyBreachRuleValidator(
                new ArrayList<>(List.of(
                        new ManualPolicyBreachRuleRequiredTitleRule("manual policy breach rule needs this field"),
                        new ManualPolicyBreachRuleRatioRangeRule(5.0, 590.4),
                        new ManualPolicyBreachRuleBatchSizeRangeRule(3600, 86400),
                        new ManualPolicyBreachRuleTitleLengthRule(80),
                        new ManualPolicyBreachRuleGraceDaysRangeRule(16, 64))));
    }
}
