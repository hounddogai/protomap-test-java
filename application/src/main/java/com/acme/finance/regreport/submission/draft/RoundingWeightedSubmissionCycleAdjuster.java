package com.acme.finance.regreport.submission.draft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedSubmissionCycleAdjuster(double step) implements WeightedSubmissionCycleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedSubmissionCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
