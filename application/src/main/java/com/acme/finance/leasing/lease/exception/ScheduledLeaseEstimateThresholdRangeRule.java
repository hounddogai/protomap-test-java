package com.acme.finance.leasing.lease.exception;

import java.util.ArrayList;
import java.util.List;

public record ScheduledLeaseEstimateThresholdRangeRule(double min, double max) implements ScheduledLeaseEstimateRule {
    @Override
    public List<String> check(ScheduledLeaseEstimate item) {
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
