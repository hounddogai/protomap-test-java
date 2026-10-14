package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.ArrayList;
import java.util.List;

public record LegacyPolicyBreachSummaryWindowDaysRangeRule(int min, int max) implements LegacyPolicyBreachSummaryRule {
    @Override
    public List<String> check(LegacyPolicyBreachSummary item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
