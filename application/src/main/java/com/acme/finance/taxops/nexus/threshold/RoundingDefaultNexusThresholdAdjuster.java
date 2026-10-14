package com.acme.finance.taxops.nexus.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultNexusThresholdAdjuster(double step) implements DefaultNexusThresholdStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultNexusThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
