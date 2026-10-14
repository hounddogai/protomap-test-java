package com.acme.finance.regreport.submission.draft;

public record CapWeightedSubmissionCycleAdjuster(double cap) implements WeightedSubmissionCycleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedSubmissionCycle item, double value) {
        return Math.min(value, cap);
    }
}
