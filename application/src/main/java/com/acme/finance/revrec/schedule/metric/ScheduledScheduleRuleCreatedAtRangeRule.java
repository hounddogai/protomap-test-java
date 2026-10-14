package com.acme.finance.revrec.schedule.metric;

import java.util.ArrayList;
import java.util.List;

public record ScheduledScheduleRuleCreatedAtRangeRule(int min, int max) implements ScheduledScheduleRuleRule {
    @Override
    public List<String> check(ScheduledScheduleRule item) {
        int value = item.getCreatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("created at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("created at %s is above %s", value, max));
        }
        return problems;
    }
}
