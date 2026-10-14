package com.acme.finance.regreport.submission.milestone;

public record CapSeasonalSubmissionSnapshotAdjuster(double cap) implements SeasonalSubmissionSnapshotModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalSubmissionSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
