package com.acme.finance.credit.limitbreach.metric;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachMetricStartsAtRangeRule(int min, int max) implements LimitBreachMetricRule {
    @Override
    public List<String> check(LimitBreachMetric item) {
        int value = item.getStartsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("starts at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("starts at %s is above %s", value, max));
        }
        return problems;
    }
}
