package com.acme.finance.regreport.validation.validationmapping;

import java.util.ArrayList;
import java.util.List;

public record ScheduledValidationMappingGraceDaysRangeRule(int min, int max) implements ScheduledValidationMappingRule {
    @Override
    public List<String> check(ScheduledValidationMapping item) {
        int value = item.getGraceDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("grace days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("grace days %s is above %s", value, max));
        }
        return problems;
    }
}
