package com.acme.finance.regreport.submission.profile;

import java.util.Map;

public record TitleSeasonalSubmissionBatchAdjuster(
        Map<String, Double> factors) implements SeasonalSubmissionBatchAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(SeasonalSubmissionBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
