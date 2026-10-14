package com.acme.finance.spendctl.spendlimit.rule;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitRuleRules {
    private SpendLimitRuleRules() {}

    public static SpendLimitRuleValidator defaultSpendLimitRuleValidator() {
        return new SpendLimitRuleValidator(
                new ArrayList<>(List.of(
                        new SpendLimitRuleCounterpartyLengthRule(255),
                        new SpendLimitRuleRequiredCodeRule("spend limit rule needs an entry"),
                        new SpendLimitRuleStartsAtRangeRule(1000, 3600),
                        new SpendLimitRuleRequiredCounterpartyRule("spend limit rule needs this field"),
                        new SpendLimitRuleCodeLengthRule(120),
                        new SpendLimitRuleRequiredPhoneRule("spend limit rule needs this field"))));
    }
}
