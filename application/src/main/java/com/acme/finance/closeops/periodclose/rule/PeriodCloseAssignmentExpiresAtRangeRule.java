package com.acme.finance.closeops.periodclose.rule;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseAssignmentExpiresAtRangeRule(int min, int max) implements PeriodCloseAssignmentRule {
    @Override
    public List<String> check(PeriodCloseAssignment item) {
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
