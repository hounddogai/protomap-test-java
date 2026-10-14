package com.acme.finance.credit.limitbreach.baseline;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachBaselineGraceDaysRangeRule(int min, int max) implements LimitBreachBaselineRule {
    @Override
    public List<String> check(LimitBreachBaseline item) {
        int value = item.getGraceDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("grace days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("grace days %s is above %s", value, max));
        }
        return problems;
    }
}
