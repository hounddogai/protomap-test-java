package com.acme.finance.spendctl.policybreach.draft;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPolicyBreachRuleRequiredLabelRule(String message) implements ScheduledPolicyBreachRuleRule {
    @Override
    public List<String> check(ScheduledPolicyBreachRule item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
