package com.acme.finance.closeops.accrual.estimate;

import java.util.ArrayList;
import java.util.List;

public record AccrualRuleDurationMinutesRangeRule(int min, int max) implements AccrualRuleRule {
    @Override
    public List<String> check(AccrualRule item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
