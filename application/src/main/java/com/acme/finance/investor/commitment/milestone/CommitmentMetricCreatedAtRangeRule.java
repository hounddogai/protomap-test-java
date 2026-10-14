package com.acme.finance.investor.commitment.milestone;

import java.util.ArrayList;
import java.util.List;

public record CommitmentMetricCreatedAtRangeRule(int min, int max) implements CommitmentMetricRule {
    @Override
    public List<String> check(CommitmentMetric item) {
        int value = item.getCreatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("created at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("created at %s is above %s", value, max));
        }
        return problems;
    }
}
