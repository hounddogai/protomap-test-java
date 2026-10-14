package com.acme.finance.spendctl.spendlimit.rule;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitScheduleBudgetRangeRule(double min, double max) implements SpendLimitScheduleRule {
    @Override
    public List<String> check(SpendLimitSchedule item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
