package com.acme.finance.closeops.reconciliation.threshold;

import java.util.ArrayList;
import java.util.List;

public record ScheduledReconciliationCycleEndsAtRangeRule(
        int min,
        int max) implements ScheduledReconciliationCycleRule {
    @Override
    public List<String> check(ScheduledReconciliationCycle item) {
        int value = item.getEndsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ends at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ends at %s is above %s", value, max));
        }
        return problems;
    }
}
