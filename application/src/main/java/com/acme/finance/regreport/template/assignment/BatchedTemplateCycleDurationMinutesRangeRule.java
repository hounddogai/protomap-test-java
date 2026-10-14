package com.acme.finance.regreport.template.assignment;

import java.util.ArrayList;
import java.util.List;

public record BatchedTemplateCycleDurationMinutesRangeRule(int min, int max) implements BatchedTemplateCycleRule {
    @Override
    public List<String> check(BatchedTemplateCycle item) {
        int value = item.getDurationMinutes();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("duration minutes %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("duration minutes %s is above %s", value, max));
        }
        return problems;
    }
}
