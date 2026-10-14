package com.acme.finance.revrec.schedule.allocation;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveScheduleAssignmentScoreRangeRule(
        double min,
        double max) implements AdaptiveScheduleAssignmentRule {
    @Override
    public List<String> check(AdaptiveScheduleAssignment item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
