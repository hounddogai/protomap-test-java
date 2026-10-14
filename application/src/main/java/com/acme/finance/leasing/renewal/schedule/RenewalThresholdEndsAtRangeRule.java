package com.acme.finance.leasing.renewal.schedule;

import java.util.ArrayList;
import java.util.List;

public record RenewalThresholdEndsAtRangeRule(int min, int max) implements RenewalThresholdRule {
    @Override
    public List<String> check(RenewalThreshold item) {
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
