package com.acme.finance.revrec.schedule.variance;

import java.util.ArrayList;
import java.util.List;

public record ScheduleSlotUpdatedAtRangeRule(int min, int max) implements ScheduleSlotRule {
    @Override
    public List<String> check(ScheduleSlot item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
