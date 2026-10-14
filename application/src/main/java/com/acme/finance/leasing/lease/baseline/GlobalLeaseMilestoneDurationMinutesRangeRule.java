package com.acme.finance.leasing.lease.baseline;

import java.util.ArrayList;
import java.util.List;

public record GlobalLeaseMilestoneDurationMinutesRangeRule(int min, int max) implements GlobalLeaseMilestoneRule {
    @Override
    public List<String> check(GlobalLeaseMilestone item) {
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
