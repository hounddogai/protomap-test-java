package com.acme.finance.investor.nav.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedNavThresholdAdjuster(double step) implements WeightedNavThresholdStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedNavThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
