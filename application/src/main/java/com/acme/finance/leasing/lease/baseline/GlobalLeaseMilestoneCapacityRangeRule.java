package com.acme.finance.leasing.lease.baseline;

import java.util.ArrayList;
import java.util.List;

public record GlobalLeaseMilestoneCapacityRangeRule(int min, int max) implements GlobalLeaseMilestoneRule {
    @Override
    public List<String> check(GlobalLeaseMilestone item) {
        int value = item.getCapacity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("capacity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("capacity %s is above %s", value, max));
        }
        return problems;
    }
}
