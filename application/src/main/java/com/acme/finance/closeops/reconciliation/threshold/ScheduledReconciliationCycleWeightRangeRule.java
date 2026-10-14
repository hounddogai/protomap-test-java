package com.acme.finance.closeops.reconciliation.threshold;

import java.util.ArrayList;
import java.util.List;

public record ScheduledReconciliationCycleWeightRangeRule(
        double min,
        double max) implements ScheduledReconciliationCycleRule {
    @Override
    public List<String> check(ScheduledReconciliationCycle item) {
        double value = item.getWeight();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("weight %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("weight %s is above %s", value, max));
        }
        return problems;
    }
}
