package com.acme.finance.investor.distribution.batch;

import java.util.ArrayList;
import java.util.List;

public record DistributionBatchScoreRangeRule(double min, double max) implements DistributionBatchRule {
    @Override
    public List<String> check(DistributionBatch item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
