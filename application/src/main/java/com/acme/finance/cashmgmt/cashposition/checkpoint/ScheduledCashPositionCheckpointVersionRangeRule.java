package com.acme.finance.cashmgmt.cashposition.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCashPositionCheckpointVersionRangeRule(
        int min,
        int max) implements ScheduledCashPositionCheckpointRule {
    @Override
    public List<String> check(ScheduledCashPositionCheckpoint item) {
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
