package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record PendingLimitBreachCheckpointTenorDaysRangeRule(
        int min,
        int max) implements PendingLimitBreachCheckpointRule {
    @Override
    public List<String> check(PendingLimitBreachCheckpoint item) {
        int value = item.getTenorDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tenor days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tenor days %s is above %s", value, max));
        }
        return problems;
    }
}
