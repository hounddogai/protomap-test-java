package com.acme.finance.spendctl.spendlimit.allocation;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitAllocationPriorityRangeRule(int min, int max) implements SpendLimitAllocationRule {
    @Override
    public List<String> check(SpendLimitAllocation item) {
        int value = item.getPriority();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("priority %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("priority %s is above %s", value, max));
        }
        return problems;
    }
}
