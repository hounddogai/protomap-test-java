package com.acme.finance.cashmgmt.pool.rule;

import java.util.ArrayList;
import java.util.List;

public record PendingPoolRuleWindowDaysRangeRule(int min, int max) implements PendingPoolRuleRule {
    @Override
    public List<String> check(PendingPoolRule item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
