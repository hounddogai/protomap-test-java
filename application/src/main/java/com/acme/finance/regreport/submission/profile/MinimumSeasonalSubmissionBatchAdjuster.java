package com.acme.finance.regreport.submission.profile;

public record MinimumSeasonalSubmissionBatchAdjuster(double minimum) implements SeasonalSubmissionBatchAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalSubmissionBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
