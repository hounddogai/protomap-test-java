package com.acme.finance.spendctl.policybreach.review;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachAssignmentRetriesRangeRule(int min, int max) implements PolicyBreachAssignmentRule {
    @Override
    public List<String> check(PolicyBreachAssignment item) {
        int value = item.getRetries();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("retries %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("retries %s is above %s", value, max));
        }
        return problems;
    }
}
