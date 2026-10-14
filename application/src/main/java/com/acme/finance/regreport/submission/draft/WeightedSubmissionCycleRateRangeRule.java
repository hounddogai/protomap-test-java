package com.acme.finance.regreport.submission.draft;

import java.util.ArrayList;
import java.util.List;

public record WeightedSubmissionCycleRateRangeRule(double min, double max) implements WeightedSubmissionCycleRule {
    @Override
    public List<String> check(WeightedSubmissionCycle item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
