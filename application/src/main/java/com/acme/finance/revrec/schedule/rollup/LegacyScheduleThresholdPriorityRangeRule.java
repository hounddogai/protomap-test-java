package com.acme.finance.revrec.schedule.rollup;

import java.util.ArrayList;
import java.util.List;

public record LegacyScheduleThresholdPriorityRangeRule(int min, int max) implements LegacyScheduleThresholdRule {
    @Override
    public List<String> check(LegacyScheduleThreshold item) {
        int value = item.getPriority();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("priority %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("priority %s is above %s", value, max));
        }
        return problems;
    }
}
