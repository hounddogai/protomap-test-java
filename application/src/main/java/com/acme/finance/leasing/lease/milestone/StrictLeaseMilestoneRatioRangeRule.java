package com.acme.finance.leasing.lease.milestone;

import java.util.ArrayList;
import java.util.List;

public record StrictLeaseMilestoneRatioRangeRule(double min, double max) implements StrictLeaseMilestoneRule {
    @Override
    public List<String> check(StrictLeaseMilestone item) {
        double value = item.getRatio();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ratio %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ratio %s is above %s", value, max));
        }
        return problems;
    }
}
