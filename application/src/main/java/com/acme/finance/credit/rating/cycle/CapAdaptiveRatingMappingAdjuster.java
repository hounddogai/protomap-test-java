package com.acme.finance.credit.rating.cycle;

public record CapAdaptiveRatingMappingAdjuster(double cap) implements AdaptiveRatingMappingStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveRatingMapping item, double value) {
        return Math.min(value, cap);
    }
}
