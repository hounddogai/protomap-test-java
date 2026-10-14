package com.acme.finance.fpna.variance.threshold;

import java.util.ArrayList;
import java.util.List;

public record PrimaryVarianceThresholdSequenceRangeRule(int min, int max) implements PrimaryVarianceThresholdRule {
    @Override
    public List<String> check(PrimaryVarianceThreshold item) {
        int value = item.getSequence();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("sequence %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("sequence %s is above %s", value, max));
        }
        return problems;
    }
}
