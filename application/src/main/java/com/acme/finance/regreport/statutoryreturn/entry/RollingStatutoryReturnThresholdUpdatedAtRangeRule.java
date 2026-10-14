package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.ArrayList;
import java.util.List;

public record RollingStatutoryReturnThresholdUpdatedAtRangeRule(
        int min,
        int max) implements RollingStatutoryReturnThresholdRule {
    @Override
    public List<String> check(RollingStatutoryReturnThreshold item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
