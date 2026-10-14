package com.acme.finance.revrec.schedule.schedulenotice;

import java.util.ArrayList;
import java.util.List;

public record DefaultScheduleMilestoneDurationMinutesRangeRule(
        int min,
        int max) implements DefaultScheduleMilestoneRule {
    @Override
    public List<String> check(DefaultScheduleMilestone item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
