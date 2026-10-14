package com.acme.finance.spendctl.policybreach.draft;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPolicyBreachRuleCostCenterLengthRule(int maxLength) implements ScheduledPolicyBreachRuleRule {
    @Override
    public List<String> check(ScheduledPolicyBreachRule item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
