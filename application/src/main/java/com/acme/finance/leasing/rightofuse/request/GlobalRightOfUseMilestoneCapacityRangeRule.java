package com.acme.finance.leasing.rightofuse.request;

import java.util.ArrayList;
import java.util.List;

public record GlobalRightOfUseMilestoneCapacityRangeRule(int min, int max) implements GlobalRightOfUseMilestoneRule {
    @Override
    public List<String> check(GlobalRightOfUseMilestone item) {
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
