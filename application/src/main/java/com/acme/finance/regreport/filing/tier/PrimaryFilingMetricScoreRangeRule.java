package com.acme.finance.regreport.filing.tier;

import java.util.ArrayList;
import java.util.List;

public record PrimaryFilingMetricScoreRangeRule(double min, double max) implements PrimaryFilingMetricRule {
    @Override
    public List<String> check(PrimaryFilingMetric item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
