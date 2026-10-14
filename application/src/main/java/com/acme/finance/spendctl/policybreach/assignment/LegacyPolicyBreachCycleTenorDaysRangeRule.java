package com.acme.finance.spendctl.policybreach.assignment;

import java.util.ArrayList;
import java.util.List;

public record LegacyPolicyBreachCycleTenorDaysRangeRule(int min, int max) implements LegacyPolicyBreachCycleRule {
    @Override
    public List<String> check(LegacyPolicyBreachCycle item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
