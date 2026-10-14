package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveRatingMappingAdjuster(double step) implements AdaptiveRatingMappingStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveRatingMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
