package com.acme.finance.revrec.billing.budget;

import java.util.ArrayList;
import java.util.List;

public record ScheduledBillingThresholdSequenceRangeRule(int min, int max) implements ScheduledBillingThresholdRule {
    @Override
    public List<String> check(ScheduledBillingThreshold item) {
        int value = item.getSequence();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("sequence %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("sequence %s is above %s", value, max));
        }
        return problems;
    }
}
