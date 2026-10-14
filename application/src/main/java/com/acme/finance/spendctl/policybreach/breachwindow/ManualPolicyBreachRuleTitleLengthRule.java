package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.ArrayList;
import java.util.List;

public record ManualPolicyBreachRuleTitleLengthRule(int maxLength) implements ManualPolicyBreachRuleRule {
    @Override
    public List<String> check(ManualPolicyBreachRule item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
