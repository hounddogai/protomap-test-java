package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.ArrayList;
import java.util.List;

public record ScheduledSpendLimitMilestoneThresholdRangeRule(
        double min,
        double max) implements ScheduledSpendLimitMilestoneRule {
    @Override
    public List<String> check(ScheduledSpendLimitMilestone item) {
        double value = item.getThreshold();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("threshold %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("threshold %s is above %s", value, max));
        }
        return problems;
    }
}
