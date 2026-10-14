package com.acme.finance.spendctl.policybreach.draft;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPolicyBreachRulePrincipalRangeRule(
        double min,
        double max) implements ScheduledPolicyBreachRuleRule {
    @Override
    public List<String> check(ScheduledPolicyBreachRule item) {
        double value = item.getPrincipal();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("principal %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("principal %s is above %s", value, max));
        }
        return problems;
    }
}
