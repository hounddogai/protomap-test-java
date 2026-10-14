package com.acme.finance.leasing.lease.rollup;

import java.util.ArrayList;
import java.util.List;

public record LeaseRollupDurationMinutesRangeRule(int min, int max) implements LeaseRollupRule {
    @Override
    public List<String> check(LeaseRollup item) {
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
