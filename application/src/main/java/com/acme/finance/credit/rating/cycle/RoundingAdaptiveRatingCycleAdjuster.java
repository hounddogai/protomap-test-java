package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveRatingCycleAdjuster(double step) implements AdaptiveRatingCycleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveRatingCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
