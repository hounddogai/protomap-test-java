package com.acme.finance.credit.limitbreach.digest;

import java.util.ArrayList;
import java.util.List;

public record PrimaryLimitBreachSegmentCreatedAtRangeRule(int min, int max) implements PrimaryLimitBreachSegmentRule {
    @Override
    public List<String> check(PrimaryLimitBreachSegment item) {
        int value = item.getCreatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("created at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("created at %s is above %s", value, max));
        }
        return problems;
    }
}
