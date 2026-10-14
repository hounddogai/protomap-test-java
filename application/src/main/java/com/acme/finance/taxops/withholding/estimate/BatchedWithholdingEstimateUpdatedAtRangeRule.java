package com.acme.finance.taxops.withholding.estimate;

import java.util.ArrayList;
import java.util.List;

public record BatchedWithholdingEstimateUpdatedAtRangeRule(int min, int max) implements BatchedWithholdingEstimateRule {
    @Override
    public List<String> check(BatchedWithholdingEstimate item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
