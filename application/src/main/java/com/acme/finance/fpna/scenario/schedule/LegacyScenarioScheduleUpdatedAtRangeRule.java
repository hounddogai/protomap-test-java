package com.acme.finance.fpna.scenario.schedule;

import java.util.ArrayList;
import java.util.List;

public record LegacyScenarioScheduleUpdatedAtRangeRule(int min, int max) implements LegacyScenarioScheduleRule {
    @Override
    public List<String> check(LegacyScenarioSchedule item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
