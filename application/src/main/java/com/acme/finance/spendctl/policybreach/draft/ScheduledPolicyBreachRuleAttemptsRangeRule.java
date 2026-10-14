package com.acme.finance.spendctl.policybreach.draft;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPolicyBreachRuleAttemptsRangeRule(int min, int max) implements ScheduledPolicyBreachRuleRule {
    @Override
    public List<String> check(ScheduledPolicyBreachRule item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
