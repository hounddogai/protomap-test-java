package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.ArrayList;
import java.util.List;

public record ManualPolicyBreachRuleRequiredTitleRule(String message) implements ManualPolicyBreachRuleRule {
    @Override
    public List<String> check(ManualPolicyBreachRule item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
