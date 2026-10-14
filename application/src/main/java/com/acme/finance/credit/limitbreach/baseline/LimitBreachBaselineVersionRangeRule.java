package com.acme.finance.credit.limitbreach.baseline;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachBaselineVersionRangeRule(int min, int max) implements LimitBreachBaselineRule {
    @Override
    public List<String> check(LimitBreachBaseline item) {
        int value = item.getVersion();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("version %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("version %s is above %s", value, max));
        }
        return problems;
    }
}
