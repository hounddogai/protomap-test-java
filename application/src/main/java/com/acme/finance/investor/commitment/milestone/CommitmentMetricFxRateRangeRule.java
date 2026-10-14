package com.acme.finance.investor.commitment.milestone;

import java.util.ArrayList;
import java.util.List;

public record CommitmentMetricFxRateRangeRule(double min, double max) implements CommitmentMetricRule {
    @Override
    public List<String> check(CommitmentMetric item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
