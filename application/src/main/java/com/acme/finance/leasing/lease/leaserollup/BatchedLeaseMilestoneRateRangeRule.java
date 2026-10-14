package com.acme.finance.leasing.lease.leaserollup;

import java.util.ArrayList;
import java.util.List;

public record BatchedLeaseMilestoneRateRangeRule(double min, double max) implements BatchedLeaseMilestoneRule {
    @Override
    public List<String> check(BatchedLeaseMilestone item) {
        double value = item.getRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("rate %s is above %s", value, max));
        }
        return problems;
    }
}
