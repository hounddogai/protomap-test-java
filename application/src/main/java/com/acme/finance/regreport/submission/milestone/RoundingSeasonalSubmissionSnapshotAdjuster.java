package com.acme.finance.regreport.submission.milestone;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalSubmissionSnapshotAdjuster(double step) implements SeasonalSubmissionSnapshotModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalSubmissionSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
