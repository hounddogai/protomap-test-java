package com.acme.finance.revrec.schedule.slot;

import java.util.ArrayList;
import java.util.List;

public record ScheduleRuleStartsAtRangeRule(int min, int max) implements ScheduleRuleRule {
    @Override
    public List<String> check(ScheduleRule item) {
        int value = item.getStartsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("starts at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("starts at %s is above %s", value, max));
        }
        return problems;
    }
}
