package com.acme.finance.leasing.rightofuse.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record PendingRightOfUseAllocationCeilingRangeRule(
        double min,
        double max) implements PendingRightOfUseAllocationRule {
    @Override
    public List<String> check(PendingRightOfUseAllocation item) {
        double value = item.getCeiling();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ceiling %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ceiling %s is above %s", value, max));
        }
        return problems;
    }
}
