package com.acme.finance.spendctl.policybreach.draft;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledPolicyBreachRuleRules {
    private ScheduledPolicyBreachRuleRules() {}

    public static ScheduledPolicyBreachRuleValidator defaultScheduledPolicyBreachRuleValidator() {
        return new ScheduledPolicyBreachRuleValidator(
                new ArrayList<>(List.of(
                        new ScheduledPolicyBreachRuleCodeLengthRule(64),
                        new ScheduledPolicyBreachRuleCostCenterLengthRule(255),
                        new ScheduledPolicyBreachRuleAttemptsRangeRule(80, 3600),
                        new ScheduledPolicyBreachRuleAllowedReviewerRule(
                                new ArrayList<>(List.of("rolling", "scheduled", "scheduled"))),
                        new ScheduledPolicyBreachRulePrincipalRangeRule(2.4, 3955.5),
                        new ScheduledPolicyBreachRuleRequiredLabelRule("scheduled policy breach rule needs a value"))));
    }
}
