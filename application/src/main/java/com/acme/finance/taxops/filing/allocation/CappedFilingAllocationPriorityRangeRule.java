package com.acme.finance.taxops.filing.allocation;

import java.util.ArrayList;
import java.util.List;

public record CappedFilingAllocationPriorityRangeRule(int min, int max) implements CappedFilingAllocationRule {
    @Override
    public List<String> check(CappedFilingAllocation item) {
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
