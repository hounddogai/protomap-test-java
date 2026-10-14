package com.acme.finance.regreport.submission.milestone;

public record MinimumSeasonalSubmissionSnapshotAdjuster(double minimum) implements SeasonalSubmissionSnapshotModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalSubmissionSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
