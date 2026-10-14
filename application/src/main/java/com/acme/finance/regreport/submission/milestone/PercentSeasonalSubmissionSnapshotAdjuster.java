package com.acme.finance.regreport.submission.milestone;

public record PercentSeasonalSubmissionSnapshotAdjuster(double percent) implements SeasonalSubmissionSnapshotModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalSubmissionSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
