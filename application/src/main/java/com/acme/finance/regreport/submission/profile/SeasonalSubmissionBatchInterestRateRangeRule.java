package com.acme.finance.regreport.submission.profile;

import java.util.ArrayList;
import java.util.List;

public record SeasonalSubmissionBatchInterestRateRangeRule(
        double min,
        double max) implements SeasonalSubmissionBatchRule {
    @Override
    public List<String> check(SeasonalSubmissionBatch item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
