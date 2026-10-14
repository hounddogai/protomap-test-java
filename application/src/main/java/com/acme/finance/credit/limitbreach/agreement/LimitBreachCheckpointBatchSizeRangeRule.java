package com.acme.finance.credit.limitbreach.agreement;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachCheckpointBatchSizeRangeRule(int min, int max) implements LimitBreachCheckpointRule {
    @Override
    public List<String> check(LimitBreachCheckpoint item) {
        int value = item.getBatchSize();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("batch size %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("batch size %s is above %s", value, max));
        }
        return problems;
    }
}
