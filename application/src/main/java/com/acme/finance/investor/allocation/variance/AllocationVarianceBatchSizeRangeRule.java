package com.acme.finance.investor.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public record AllocationVarianceBatchSizeRangeRule(int min, int max) implements AllocationVarianceRule {
    @Override
    public List<String> check(AllocationVariance item) {
        int value = item.getBatchSize();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("batch size %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("batch size %s is above %s", value, max));
        }
        return problems;
    }
}
