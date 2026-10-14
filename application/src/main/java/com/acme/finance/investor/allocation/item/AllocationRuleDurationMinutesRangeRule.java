package com.acme.finance.investor.allocation.item;

import java.util.ArrayList;
import java.util.List;

public record AllocationRuleDurationMinutesRangeRule(int min, int max) implements AllocationRuleRule {
    @Override
    public List<String> check(AllocationRule item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
