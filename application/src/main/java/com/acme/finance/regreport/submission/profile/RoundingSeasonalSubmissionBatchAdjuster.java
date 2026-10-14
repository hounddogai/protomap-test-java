package com.acme.finance.regreport.submission.profile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalSubmissionBatchAdjuster(double step) implements SeasonalSubmissionBatchAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalSubmissionBatch item, double value) {
        return Numbers.roundTo(value, step);
    }
}
