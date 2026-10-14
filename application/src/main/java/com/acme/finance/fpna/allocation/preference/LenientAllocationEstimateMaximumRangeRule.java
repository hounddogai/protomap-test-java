package com.acme.finance.fpna.allocation.preference;

import java.util.ArrayList;
import java.util.List;

public record LenientAllocationEstimateMaximumRangeRule(
        double min,
        double max) implements LenientAllocationEstimateRule {
    @Override
    public List<String> check(LenientAllocationEstimate item) {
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
