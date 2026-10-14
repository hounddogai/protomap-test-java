package com.acme.finance.revrec.schedule.agreement;

import java.util.ArrayList;
import java.util.List;

public record ScheduleAssignmentValueDateRangeRule(int min, int max) implements ScheduleAssignmentRule {
    @Override
    public List<String> check(ScheduleAssignment item) {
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
