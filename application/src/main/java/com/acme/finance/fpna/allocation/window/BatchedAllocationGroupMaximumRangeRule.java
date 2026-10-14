package com.acme.finance.fpna.allocation.window;

import java.util.ArrayList;
import java.util.List;

public record BatchedAllocationGroupMaximumRangeRule(double min, double max) implements BatchedAllocationGroupRule {
    @Override
    public List<String> check(BatchedAllocationGroup item) {
        double value = item.getMaximum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("maximum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("maximum %s is above %s", value, max));
        }
        return problems;
    }
}
