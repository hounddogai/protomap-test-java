package com.acme.finance.leasing.rightofuse.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record PendingRightOfUseAllocationRatioRangeRule(
        double min,
        double max) implements PendingRightOfUseAllocationRule {
    @Override
    public List<String> check(PendingRightOfUseAllocation item) {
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
