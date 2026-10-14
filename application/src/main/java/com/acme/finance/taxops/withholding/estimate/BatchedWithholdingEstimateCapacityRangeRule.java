package com.acme.finance.taxops.withholding.estimate;

import java.util.ArrayList;
import java.util.List;

public record BatchedWithholdingEstimateCapacityRangeRule(int min, int max) implements BatchedWithholdingEstimateRule {
    @Override
    public List<String> check(BatchedWithholdingEstimate item) {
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
