package com.acme.finance.closeops.periodclose.rule;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseRuleWindowDaysRangeRule(int min, int max) implements PeriodCloseRuleRule {
    @Override
    public List<String> check(PeriodCloseRule item) {
        int value = item.getWindowDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("window days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("window days %s is above %s", value, max));
        }
        return problems;
    }
}
