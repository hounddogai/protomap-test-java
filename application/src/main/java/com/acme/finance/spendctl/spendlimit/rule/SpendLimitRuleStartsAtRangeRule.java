package com.acme.finance.spendctl.spendlimit.rule;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitRuleStartsAtRangeRule(int min, int max) implements SpendLimitRuleRule {
    @Override
    public List<String> check(SpendLimitRule item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
