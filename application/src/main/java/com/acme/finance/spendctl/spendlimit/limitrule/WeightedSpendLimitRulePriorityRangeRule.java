package com.acme.finance.spendctl.spendlimit.limitrule;

import java.util.ArrayList;
import java.util.List;

public record WeightedSpendLimitRulePriorityRangeRule(int min, int max) implements WeightedSpendLimitRuleRule {
    @Override
    public List<String> check(WeightedSpendLimitRule item) {
        int value = item.getPriority();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("priority %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
