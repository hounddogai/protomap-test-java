package com.acme.finance.investor.distribution.claim;

import java.util.ArrayList;
import java.util.List;

public record DistributionEstimateBatchSizeRangeRule(int min, int max) implements DistributionEstimateRule {
    @Override
    public List<String> check(DistributionEstimate item) {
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
