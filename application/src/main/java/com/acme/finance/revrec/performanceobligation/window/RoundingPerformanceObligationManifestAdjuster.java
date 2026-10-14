package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPerformanceObligationManifestAdjuster(double step) implements PerformanceObligationManifestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PerformanceObligationManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
