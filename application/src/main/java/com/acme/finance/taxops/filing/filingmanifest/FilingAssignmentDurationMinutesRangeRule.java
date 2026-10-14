package com.acme.finance.taxops.filing.filingmanifest;

import java.util.ArrayList;
import java.util.List;

public record FilingAssignmentDurationMinutesRangeRule(int min, int max) implements FilingAssignmentRule {
    @Override
    public List<String> check(FilingAssignment item) {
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
