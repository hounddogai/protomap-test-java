package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.ArrayList;
import java.util.List;

public record ManualPolicyBreachRuleGraceDaysRangeRule(int min, int max) implements ManualPolicyBreachRuleRule {
    @Override
    public List<String> check(ManualPolicyBreachRule item) {
        int value = item.getGraceDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("grace days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("grace days %s is above %s", value, max));
        }
        return problems;
    }
}
