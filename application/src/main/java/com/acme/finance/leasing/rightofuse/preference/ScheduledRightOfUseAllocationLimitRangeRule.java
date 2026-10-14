package com.acme.finance.leasing.rightofuse.preference;

import java.util.ArrayList;
import java.util.List;

public record ScheduledRightOfUseAllocationLimitRangeRule(
        int min,
        int max) implements ScheduledRightOfUseAllocationRule {
    @Override
    public List<String> check(ScheduledRightOfUseAllocation item) {
        int value = item.getLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("limit %s is above %s", value, max));
        }
        return problems;
    }
}
