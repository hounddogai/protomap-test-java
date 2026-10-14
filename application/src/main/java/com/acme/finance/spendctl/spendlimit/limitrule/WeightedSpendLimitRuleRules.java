package com.acme.finance.spendctl.spendlimit.limitrule;

import java.util.ArrayList;
import java.util.List;

public final class WeightedSpendLimitRuleRules {
    private WeightedSpendLimitRuleRules() {}

    public static WeightedSpendLimitRuleValidator defaultWeightedSpendLimitRuleValidator() {
        return new WeightedSpendLimitRuleValidator(
                new ArrayList<>(List.of(
                        new WeightedSpendLimitRuleRequiredLabelRule("weighted spend limit rule needs this field"),
                        new WeightedSpendLimitRuleAllowedCountryRule(new ArrayList<>(List.of("pending", "capped"))),
                        new WeightedSpendLimitRuleLabelLengthRule(255),
                        new WeightedSpendLimitRulePriorityRangeRule(16, 3600),
                        new WeightedSpendLimitRuleCountryLengthRule(255))));
    }
}
