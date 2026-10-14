package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveNexusBundleAdjuster(double step) implements AdaptiveNexusBundleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveNexusBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
