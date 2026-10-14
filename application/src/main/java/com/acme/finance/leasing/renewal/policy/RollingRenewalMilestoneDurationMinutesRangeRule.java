package com.acme.finance.leasing.renewal.policy;

import java.util.ArrayList;
import java.util.List;

public record RollingRenewalMilestoneDurationMinutesRangeRule(int min, int max) implements RollingRenewalMilestoneRule {
    @Override
    public List<String> check(RollingRenewalMilestone item) {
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
