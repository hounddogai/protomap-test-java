package com.acme.finance.revrec.performanceobligation.window;

public record MinimumPerformanceObligationManifestAdjuster(
        double minimum) implements PerformanceObligationManifestStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PerformanceObligationManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
