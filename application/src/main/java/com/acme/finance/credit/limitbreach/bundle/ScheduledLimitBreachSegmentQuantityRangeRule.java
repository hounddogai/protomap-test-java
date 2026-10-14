package com.acme.finance.credit.limitbreach.bundle;

import java.util.ArrayList;
import java.util.List;

public record ScheduledLimitBreachSegmentQuantityRangeRule(
        int min,
        int max) implements ScheduledLimitBreachSegmentRule {
    @Override
    public List<String> check(ScheduledLimitBreachSegment item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
