package com.acme.finance.investor.allocation.allocationassignment;

import java.util.ArrayList;
import java.util.List;

public record FallbackAllocationAssignmentRetriesRangeRule(
        int min,
        int max) implements FallbackAllocationAssignmentRule {
    @Override
    public List<String> check(FallbackAllocationAssignment item) {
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
