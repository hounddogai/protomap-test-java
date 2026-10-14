package com.acme.finance.credit.limitbreach.request;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachRuleRules {
    private LimitBreachRuleRules() {}

    public static LimitBreachRuleValidator defaultLimitBreachRuleValidator() {
        return new LimitBreachRuleValidator(
                new ArrayList<>(List.of(
                        new LimitBreachRuleThresholdRangeRule(9.7, 135.4),
                        new LimitBreachRuleRequiredCodeRule("limit breach rule needs this field"),
                        new LimitBreachRuleChecksumLengthRule(1000))));
    }
}
