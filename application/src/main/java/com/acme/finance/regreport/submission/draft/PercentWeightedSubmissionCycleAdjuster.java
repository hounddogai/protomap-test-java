package com.acme.finance.regreport.submission.draft;

public record PercentWeightedSubmissionCycleAdjuster(double percent) implements WeightedSubmissionCycleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedSubmissionCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
