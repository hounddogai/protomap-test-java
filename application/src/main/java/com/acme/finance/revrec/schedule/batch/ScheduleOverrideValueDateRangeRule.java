package com.acme.finance.revrec.schedule.batch;

import java.util.ArrayList;
import java.util.List;

public record ScheduleOverrideValueDateRangeRule(int min, int max) implements ScheduleOverrideRule {
    @Override
    public List<String> check(ScheduleOverride item) {
        int value = item.getValueDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("value date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("value date %s is above %s", value, max));
        }
        return problems;
    }
}
