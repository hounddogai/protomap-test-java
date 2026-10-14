package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.ArrayList;
import java.util.List;

public record ManualPolicyBreachRuleBatchSizeRangeRule(int min, int max) implements ManualPolicyBreachRuleRule {
    @Override
    public List<String> check(ManualPolicyBreachRule item) {
        int value = item.getBatchSize();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("batch size %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("batch size %s is above %s", value, max));
        }
        return problems;
    }
}
