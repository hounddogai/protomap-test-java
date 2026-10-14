package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.ArrayList;
import java.util.List;

public record RollingStatutoryReturnEstimateBatchSizeRangeRule(
        int min,
        int max) implements RollingStatutoryReturnEstimateRule {
    @Override
    public List<String> check(RollingStatutoryReturnEstimate item) {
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
