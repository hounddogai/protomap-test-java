package com.acme.finance.revrec.schedule.group;

import java.util.ArrayList;
import java.util.List;

public record ScheduleCheckpointBatchSizeRangeRule(int min, int max) implements ScheduleCheckpointRule {
    @Override
    public List<String> check(ScheduleCheckpoint item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
