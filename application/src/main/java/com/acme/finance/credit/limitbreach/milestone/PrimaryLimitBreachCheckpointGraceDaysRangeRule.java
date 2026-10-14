package com.acme.finance.credit.limitbreach.milestone;

import java.util.ArrayList;
import java.util.List;

public record PrimaryLimitBreachCheckpointGraceDaysRangeRule(
        int min,
        int max) implements PrimaryLimitBreachCheckpointRule {
    @Override
    public List<String> check(PrimaryLimitBreachCheckpoint item) {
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
