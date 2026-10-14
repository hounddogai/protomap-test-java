package com.acme.finance.revrec.schedule.schedulebatch;

import java.util.ArrayList;
import java.util.List;

public record ScheduleTemplateExpiresAtRangeRule(int min, int max) implements ScheduleTemplateRule {
    @Override
    public List<String> check(ScheduleTemplate item) {
        int value = item.getExpiresAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("expires at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("expires at %s is above %s", value, max));
        }
        return problems;
    }
}
