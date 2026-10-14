package com.acme.finance.revrec.schedule.allocation;

import java.util.ArrayList;
import java.util.List;

public record ScheduleTargetSequenceRangeRule(int min, int max) implements ScheduleTargetRule {
    @Override
    public List<String> check(ScheduleTarget item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
