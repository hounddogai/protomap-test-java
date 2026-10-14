package com.acme.finance.cashmgmt.sweep.cycle;

import java.util.ArrayList;
import java.util.List;

public record TieredSweepCycleRetriesRangeRule(int min, int max) implements TieredSweepCycleRule {
    @Override
    public List<String> check(TieredSweepCycle item) {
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
