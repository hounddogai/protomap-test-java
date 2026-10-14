package com.acme.finance.regreport.submission.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalSubmissionCycleAdjuster(double step) implements GlobalSubmissionCycleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalSubmissionCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
